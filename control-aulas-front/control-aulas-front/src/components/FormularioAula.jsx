export default function FormularioAula({
  nuevaAula,
  setNuevaAula,
  centros,
  onAgregar,
}) {
 
  function handleChange(e) {
    const { name, value, type, checked } = e.target;
    setNuevaAula((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  }

  return (
    <form className="formulario" onSubmit={onAgregar}>
      <h2>Añadir nueva aula</h2>

      <label>
        Número de aula
        <input
          type="number"
          name="numeroAula"
          value={nuevaAula.numeroAula}
          onChange={handleChange}
          required
          min="1"
        />
      </label>

      <label>
        Comentario
        <input
          type="text"
          name="comentarios"
          value={nuevaAula.comentarios}
          onChange={handleChange}
        />
      </label>

      <label className="label-check">
        <input
          type="checkbox"
          name="esAulaOrdenadores"
          checked={nuevaAula.esAulaOrdenadores}
          onChange={handleChange}
        />
        Aula de ordenadores
      </label>

      {/* OPCIONAL 2: selector de centro */}
      <label>
        Centro
        <select
          name="centroId"
          value={nuevaAula.centroId}
          onChange={handleChange}
          required
        >
          <option value="">-- Selecciona un centro --</option>
          {centros.map((c) => (
            <option key={c.id} value={c.id}>
              {c.nombre} ({c.localidad})
            </option>
          ))}
        </select>
      </label>

      <button type="submit" className="btn-agregar">
        ➕ Añadir aula
      </button>
    </form>
  );
}