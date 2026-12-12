const API_URL = 'http://localhost:8080/api'

export async function thirrApi(rruga, opsionet = {}) {
  const pergjigjja = await fetch(`${API_URL}${rruga}`, {
    headers: { 'Content-Type': 'application/json' },
    ...opsionet,
  })

  if (!pergjigjja.ok) {
    const mesazhi = await pergjigjja.text()
    throw new Error(mesazhi || `Gabim ${pergjigjja.status}`)
  }

  if (pergjigjja.status === 204) {
    return null
  }

  return pergjigjja.json()
}