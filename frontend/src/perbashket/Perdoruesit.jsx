import { useState, useEffect } from 'react'
import { thirrApi } from './api'

function Perdoruesit() {
  const [perdoruesit, setPerdoruesit] = useState([])
  const [email, setEmail] = useState('')
  const [fjalekalimi, setFjalekalimi] = useState('')
  const [roli, setRoli] = useState('INSTITUCION')
  const [institucionId, setInstitucionId] = useState('')
  const [koordinatorId, setKoordinatorId] = useState('')
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')

  async function ngarko() {
    try {
      const teDhenat = await thirrApi('/perdoruesit')
      setPerdoruesit(teDhenat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  useEffect(() => {
    ngarko()
  }, [])

  async function shto(e) {
    e.preventDefault()
    setMesazhi('')
    setGabimi('')

    const perdoruesi = {
      email: email,
      fjalekalimi: fjalekalimi,
      roli: roli,
      institucionId: null,
      koordinatorId: null,
    }
    if (roli === 'INSTITUCION') {
      perdoruesi.institucionId = Number(institucionId)
    }
    if (roli === 'KOORDINATOR') {
      perdoruesi.koordinatorId = Number(koordinatorId)
    }

    try {
      await thirrApi('/perdoruesit', {
        method: 'POST',
        body: JSON.stringify(perdoruesi),
      })
      setMesazhi('Përdoruesi u shtua.')
      setEmail('')
      setFjalekalimi('')
      setInstitucionId('')
      setKoordinatorId('')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  async function fshi(id, email) {
    if (!window.confirm('A jeni i sigurt që doni ta fshini ' + email + '?')) {
      return
    }
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/perdoruesit/' + id, { method: 'DELETE' })
      setMesazhi('Përdoruesi u fshi.')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }
  
  let fushaId
  if (roli === 'INSTITUCION') {
    fushaId = (
      <div>
        <label>Institucioni (ID) *</label>
        <input
          type="number"
          min="1"
          value={institucionId}
          onChange={(e) => setInstitucionId(e.target.value)}
          placeholder="p.sh. 1 për Komunën e Prishtinës"
          required
        />
      </div>
    )
  } else {
    fushaId = (
      <div>
        <label>Koordinatori (ID) *</label>
        <input
          type="number"
          min="1"
          value={koordinatorId}
          onChange={(e) => setKoordinatorId(e.target.value)}
          placeholder="p.sh. 1"
          required
        />
      </div>
    )
  }

  return (
    <div>
      <h2>Përdoruesit e sistemit</h2>
      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>

      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Email</th>
            <th>Roli</th>
            <th>Institucioni</th>
            <th>Koordinatori</th>
            <th>Veprimi</th>
          </tr>
        </thead>
        <tbody>
          {perdoruesit.map((p) => (
            <tr key={p.id}>
              <td>{p.id}</td>
              <td>{p.email}</td>
              <td>{p.roli}</td>
              <td>{p.institucionId}</td>
              <td>{p.koordinatorId}</td>
              <td>
                <button className="btn btn-tabele btn-refuzo" onClick={() => fshi(p.id, p.email)}>
                  Fshi
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <form onSubmit={shto}>
        <h3>Shto përdorues</h3>

        <label>Email *</label>
        <input
          type="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <label>Fjalëkalimi *</label>
        <input
          type="password"
          minLength="6"
          value={fjalekalimi}
          onChange={(e) => setFjalekalimi(e.target.value)}
          required
        />

        <label>Roli *</label>
        <select value={roli} onChange={(e) => setRoli(e.target.value)}>
          <option value="INSTITUCION">Institucion</option>
          <option value="KOORDINATOR">Koordinator</option>
        </select>

        {fushaId}

        <button type="submit" className="btn">Shto përdoruesin</button>
      </form>
    </div>
  )
}

export default Perdoruesit