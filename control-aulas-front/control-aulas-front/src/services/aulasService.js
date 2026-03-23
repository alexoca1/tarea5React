const BASE_URL = "http://localhost:8090";

// AULAS 
export async function getAulas() {
  const res = await fetch(`${BASE_URL}/aulas`);
  if (!res.ok) throw new Error("Error al obtener aulas");
  return res.json();
}

export async function createAula(aula) {
  const res = await fetch(`${BASE_URL}/aulas`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(aula),
  });
  if (!res.ok) throw new Error("Error al crear aula");
  return res.json();
}

export async function deleteAula(id) {
  const res = await fetch(`${BASE_URL}/aulas/${id}`, { method: "DELETE" });
  if (!res.ok) throw new Error("Error al eliminar aula");
}

export async function incrementarContador(id) {
  const res = await fetch(`${BASE_URL}/aulas/${id}/contador`, {
    method: "PATCH",
  });
  if (!res.ok) throw new Error("Error al incrementar contador");
  return res.json();
}

// CENTROS 
export async function getCentros() {
  const res = await fetch(`${BASE_URL}/centros`);
  if (!res.ok) throw new Error("Error al obtener centros");
  return res.json();
}
