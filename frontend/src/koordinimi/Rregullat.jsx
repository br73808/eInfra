import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'

function Rregullat() {
  const [rregullat, setRregullat] = useState([])
  const [emertimi, setEmertimi] = useState('NentokesoriParaSiperfaqesorit')
  const [pershkrimi, setPershkrimi] = useState('')
  const [prioriteti, setPrioriteti] = useState('')
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')

  async function ngarko() {
    try {
      const teDhenat = await thirrApi('/rregullat')
      setRregullat(teDhenat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  useEffect(() => {
    ngarko()
  }, [])

  async function ndryshoAktivitetin(id) {
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/rregullat/' + id + '/aktiviteti', { method: 'PATCH' })
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  async function shto(e) {
    e.preventDefault()
    setMesazhi('')
    setGabimi('')

    const rregulli = {
      emertimi: emertimi,
      pershkrimi: pershkrimi,
      prioriteti: Number(prioriteti),
    }

    try {
      await thirrApi('/rregullat', {
        method: 'POST',
        body: JSON.stringify(rregulli),
      })
      setMesazhi('Rregulli u shtua.')
      setPershkrimi('')
      setPrioriteti('')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  let tabela
  if (rregullat.length === 0) {
    tabela = <p>Nuk ka rregulla.</p>
  } else {
    tabela = (
      <table>
        <thead>
          <tr>
            <th>Prioriteti</th>
            <th>Emërtimi</th>
            <th>Përshkrimi</th>
            <th>Statusi</th>
            <th>Veprimi</th>
          </tr>
        </thead>
        <tbody>
          {rregullat.map((rregulli) => {
            let statusi = (
              <span className="statusi rregull-joaktiv">Joaktiv</span>
            )
            let teksti = 'Aktivizo'
            if (rregulli.aktiv) {
              statusi = <span className="statusi rregull-aktiv">Aktiv</span>
              teksti = 'Çaktivizo'
            }

            return (
              <tr key={rregulli.id}>
                <td>{rregulli.prioriteti}</td>
                <td>{rregulli.emertimi}</td>
                <td>{rregulli.pershkrimi}</td>
                <td>{statusi}</td>
                <td>
                  <button className="btn btn-tabele" onClick={() => ndryshoAktivitetin(rregulli.id)}>
                    {teksti}
                  </button>
                </td>
              </tr>
            )
          })}
        </tbody>
      </table>
    )
  }

  return (
    <div>
      <h2>Rregullat e prioritetit</h2>
      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>
      {tabela}

      <form onSubmit={shto}>
        <h3>Shto rregull</h3>

        <label>Strategjia *</label>
        <select value={emertimi} onChange={(e) => setEmertimi(e.target.value)}>
          <option value="NentokesoriParaSiperfaqesorit">Nëntokësori para sipërfaqësorit</option>
          <option value="MeIHershmiIPari">Më i hershmi i pari</option>
        </select>

        <label>Përshkrimi</label>
        <input
          value={pershkrimi}
          onChange={(e) => setPershkrimi(e.target.value)}
          placeholder="p.sh. Punimet nëntokësore kryhen të parat"
        />

        <label>Prioriteti *</label>
        <input
          type="number"
          min="1"
          value={prioriteti}
          onChange={(e) => setPrioriteti(e.target.value)}
          required
        />

        <button type="submit" className="btn">Shto rregullin</button>
      </form>
    </div>
  )
}

export default Rregullat