import { useState, useEffect } from "react";
import ListadoAulas from "./components/ListadoAulas";
import FormularioAula from "./components/FormularioAula";
import { getAulas, createAula, deleteAula, getCentros, incrementarContador } from "./services/aulasService";
import "./App.css";

// Estado inicial del formulario
const FORM_INICIAL = {
  numeroAula: "",
  comentarios: "",
  esAulaOrdenadores: false,
  centroId: "",
};

export default function App() {
  // ── ESTADOS ───────────────────────────────────────────
  const [aulas, setAulas]           = useState([]);
  const [centros, setCentros]       = useState([]);
  const [nuevaAula, setNuevaAula]   = useState(FORM_INICIAL);
  const [error, setError]           = useState(null);
  const [soloOrdenadores, setSoloOrdenadores] = useState(false);
  const [orden, setOrden]           = useState(null); // "asc" | "desc" | null

  //  CARGA INICIAL 
  useEffect(() => {
    getAulas()
      .then(setAulas)
      .catch(() => setError("No se pudo conectar con el servidor"));

    getCentros()
      .then(setCentros)
      .catch(() => setError("No se pudieron cargar los centros"));
  }, []);

  //  FILTRADO Y ORDENACIÓN 
  const aulasFiltradas = aulas
    .filter((a) => (soloOrdenadores ? a.esAulaOrdenadores : true))
    .sort((a, b) => {
      if (orden === "asc")  return a.numeroAula - b.numeroAula;
      if (orden === "desc") return b.numeroAula - a.numeroAula;
      return 0;
    });

  // AÑADIR AULA
  async function agregarAula(e) {
    e.preventDefault();
    if (!nuevaAula.centroId) {
      setError("Debes seleccionar un centro");
      return;
    }
    try {
      const aulaAEnviar = {
        numeroAula: parseInt(nuevaAula.numeroAula),
        comentarios: nuevaAula.comentarios,
        esAulaOrdenadores: nuevaAula.esAulaOrdenadores,
        contador: 0,
        centro: { id: parseInt(nuevaAula.centroId) },
      };
      // Debug: 
      console.log("Enviando al backend:", JSON.stringify(aulaAEnviar));
      const aulaCreada = await createAula(aulaAEnviar);
      setAulas((prev) => [...prev, aulaCreada]);
      setNuevaAula(FORM_INICIAL);
      setError(null);
    } catch {
      setError("Error al crear el aula");
    }
  }

  // BORRAR AULA 
  async function borrarAula(id) {
    try {
      await deleteAula(id);
      setAulas((prev) => prev.filter((a) => a.id !== id));
    } catch {
      setError("Error al eliminar el aula");
    }
  }

  //  INCREMENTAR CONTADOR 
  async function sumarUso(id) {
    try {
      const aulaActualizada = await incrementarContador(id);
      
      setAulas((prev) =>
        prev.map((a) => (a.id === id ? aulaActualizada : a))
      );
    } catch {
      setError("Error al incrementar el contador");
    }
  }

  
  return (
    <div className="app">
      <h1>Control de Aulas</h1>

      {error && <p className="error">{error}</p>}

      {/* Botones de control */}
      <div className="controles">
        <button onClick={() => setOrden("asc")}  className={orden === "asc"  ? "activo" : ""}>
          ↑ Ordenar ascendente
        </button>
        <button onClick={() => setOrden("desc")} className={orden === "desc" ? "activo" : ""}>
          ↓ Ordenar descendente
        </button>
        <button
          onClick={() => setSoloOrdenadores((prev) => !prev)}
          className={soloOrdenadores ? "activo" : ""}
        >
          {soloOrdenadores ? "🖥️ Solo ordenadores" : "📋 Todas las aulas"}
        </button>
      </div>

      {/* Listado */}
      <ListadoAulas aulas={aulasFiltradas} onBorrar={borrarAula} onIncrementarContador={sumarUso} />

      {/* Formulario */}
      <FormularioAula
        nuevaAula={nuevaAula}
        setNuevaAula={setNuevaAula}
        centros={centros}
        onAgregar={agregarAula}
      />
    </div>
  );
}