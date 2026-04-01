import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Thermometer, Droplets, AlertTriangle, CheckCircle, Snowflake } from 'lucide-react';

function App() {
  const [lecturas, setLecturas] = useState([]);

  const fetchLecturas = async () => {
    try {
      const response = await axios.get('http://localhost:8080/api/v1/lecturas', {
        auth: {
          username: 'admin',
          password: '1234' 
        }
      });
      setLecturas(response.data.reverse());
    } catch (error) {
      console.error("Error conectando con el servidor de Spring Boot", error);
    }
  };

  useEffect(() => {
    fetchLecturas();
    const intervalo = setInterval(fetchLecturas, 10000);
    return () => clearInterval(intervalo);
  }, []);

  return (
    <div className="min-h-screen bg-gray-100 p-8 font-sans">
      <header className="mb-8 flex justify-between items-center">
        <div>
          <h1 className="text-3xl font-bold text-gray-800 tracking-tight">Panel de Control de Cámaras</h1>
          <p className="text-gray-600 font-medium italic">Gestión Integral de Cadena de Frío y Humedad</p>
        </div>
        <div className="bg-white px-4 py-2 rounded-lg shadow-sm border border-green-100 text-sm font-bold text-green-600 flex items-center gap-2">
          <div className="w-2 h-2 bg-green-500 rounded-full animate-ping"></div>
          MONITOREO EN VIVO
        </div>
      </header>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {lecturas.map((item) => {
          const temp = item.temperatura;
          const hum = item.humedad;
          const nombre = item.nombreCamara.toLowerCase();
          
          let esPeligroso = false;
          let mensajeEstado = "Estado Óptimo";

          // Lógica de Temperatura
          if (nombre.includes('carne')) {
            if (temp > 4) {
              esPeligroso = true;
              mensajeEstado = "ALERTA: Calor en Carne";
            } else if (temp < 0) {
              esPeligroso = true;
              mensajeEstado = "ALERTA: Congelación Carne";
            }
          } else if (nombre.includes('congelado')) {
            if (temp > -15) {
              esPeligroso = true;
              mensajeEstado = "ALERTA: Descongelación";
            } else if (temp < -25) {
              esPeligroso = true;
              mensajeEstado = "AVISO: Frío Excesivo";
            }
          }

          // Lógica de Humedad (Peligro si < 70% o > 95%)
          const humedadFueraDeRango = hum < 70 || hum > 95;
          if (humedadFueraDeRango) {
            esPeligroso = true;
            mensajeEstado = hum < 70 ? "ALERTA: Aire Seco" : "ALERTA: Humedad Excesiva";
          }

          return (
            <div key={item.id} className={`bg-white rounded-2xl shadow-lg border-l-[10px] ${esPeligroso ? 'border-red-500' : 'border-green-500'} p-6 transition-all hover:shadow-2xl`}>
              <div className="flex justify-between items-start mb-4">
                <div>
                  <h2 className="text-xl font-extrabold text-gray-700 uppercase leading-none mb-1">{item.nombreCamara}</h2>
                  <span className={`text-[10px] font-black uppercase px-2 py-0.5 rounded-full ${esPeligroso ? 'bg-red-100 text-red-600' : 'bg-green-100 text-green-600'}`}>
                    {mensajeEstado}
                  </span>
                </div>
                {esPeligroso ? <AlertTriangle className="text-red-500" /> : <CheckCircle className="text-green-500" />}
              </div>
              
              <div className="space-y-5">
                {/* Sección Temperatura */}
                <div className="flex items-center gap-4 bg-gray-50 p-3 rounded-xl border border-gray-100">
                  {temp < 0 ? <Snowflake className="text-blue-400" size={32} /> : <Thermometer className="text-orange-500" size={32} />}
                  <div>
                    <p className="text-[10px] uppercase font-bold text-gray-400 leading-none">Temperatura</p>
                    <span className={`text-3xl font-mono font-bold ${esPeligroso && (temp > 4 || temp < -15 || temp < 0) ? 'text-red-600' : 'text-gray-800'}`}>
                      {temp.toFixed(1)}°C
                    </span>
                  </div>
                </div>
                
                {/* Sección Humedad */}
                <div className="flex items-center gap-4 bg-gray-50 p-3 rounded-xl border border-gray-100">
                  <Droplets className={`${humedadFueraDeRango ? "text-red-500 animate-pulse" : "text-cyan-500"}`} size={32} />
                  <div>
                    <p className="text-[10px] uppercase font-bold text-gray-400 leading-none">Humedad Relativa</p>
                    <span className={`text-3xl font-mono font-bold ${humedadFueraDeRango ? "text-red-600" : "text-gray-800"}`}>
                      {hum}% <small className="text-sm">HR</small>
                    </span>
                  </div>
                </div>
              </div>

              <div className="mt-6 text-[10px] text-gray-400 border-t pt-3 flex justify-between font-medium">
                <span>LECTURA #{item.id}</span>
                <span>SINC: {item.fechaRegistro}</span>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
}

export default App;