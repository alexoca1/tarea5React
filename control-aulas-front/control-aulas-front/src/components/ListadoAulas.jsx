export default function ListadoAulas({ aulas, onBorrar, onIncrementarContador }) {
  if (aulas.length === 0) {
    return <p className="no-aulas">No hay ningún aula en la base de datos.</p>;
  }

  return (
    <ul className="listado">
      {aulas.map((aula) => (
        <li key={aula.id} className="aula-item">
          <span className="aula-numero">
            {aula.esAulaOrdenadores && <span title="Aula de ordenadores">🖥️ </span>}
            Aula {aula.numeroAula}
          </span>
          <span className="aula-comentario">{aula.comentarios}</span>
          {aula.centro && (
            <span className="aula-centro"> {aula.centro.id}</span>
          )}
          {/* OPCIONAL 1: contador de usos */}
          <span className="aula-contador" title="Número de usos">
             {aula.contador ?? 0}
          </span>
          <button
            className="btn-contador"
            onClick={() => onIncrementarContador(aula.id)}
            title="Registrar uso"
          >
            +1 Uso
          </button>
          <button
            className="btn-borrar"
            onClick={() => onBorrar(aula.id)}
            title="Eliminar aula"
          >
             Borrar
          </button>
        </li>
      ))}
    </ul>
  );
}