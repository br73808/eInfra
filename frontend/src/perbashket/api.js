const API_URL = 'http://localhost:8080/api'

export async function thirrApi(rruga, opsionet = {}) {
  const headers = { 'Content-Type': 'application/json' }

  const perdoruesi = JSON.parse(localStorage.getItem('perdoruesi'))
  if (perdoruesi && perdoruesi.institucionId) {
    headers['X-Institucion-Id'] = perdoruesi.institucionId
  }
  if (perdoruesi && perdoruesi.koordinatorId) {
    headers['X-Koordinator-Id'] = perdoruesi.koordinatorId
  }
  if (perdoruesi && perdoruesi.roli) {
    headers['X-Roli'] = perdoruesi.roli
  }

  const pergjigjja = await fetch(`${API_URL}${rruga}`, {
    ...opsionet,
    headers: headers,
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