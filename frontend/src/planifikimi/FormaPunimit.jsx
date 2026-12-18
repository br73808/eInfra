import { useState } from 'react'
import { thirrApi } from '../perbashket/api'

function FormaPunimit() {
  const [pershkrimi, setPershkrimi] = useState('')
  const [lloji, setLloji] = useState('NENTOKESOR')
  const [segmentId, setSegmentId] = useState('')
  const [dataFillimit, setDataFillimit] = useState('')
  const [dataPerfundimit, setDataPerfundimit] = useState('')
  const [llojiInstalimit, setLlojiInstalimit] = useState('')
  const [thellesia, setThellesia] = useState('')
  const [llojiShtreses, setLlojiShtreses] = useState('')
  const [siperfaqja, setSiperfaqja] = useState('')
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')

  async function regjistro(e) {
    e.preventDefault()
    setMesazhi('')
    setGabimi('')

    if (dataFillimit > dataPerfundimit) {
      setGabimi('Data e fillimit duhet të jetë para datës së përfundimit.')
      return
    }

    const punimi = {
      pershkrimi: pershkrimi,
      lloji: lloji,
      segmentId: segmentId,
      dataFillimit: dataFillimit,
      dataPerfundimit: dataPerfundimit,
      llojiInstalimit: llojiInstalimit,
      thellesia: thellesia,
      llojiShtreses: llojiShtreses,
      siperfaqja: siperfaqja,
    }

    try {
      await thirrApi('/punimet', {
        method: 'POST',
        body: JSON.stringify(punimi),
      })
      setMesazhi('Punimi u regjistrua me sukses.')
      setPershkrimi('')
      setSegmentId('')
      setDataFillimit('')
      setDataPerfundimit('')
      setLlojiInstalimit('')
      setThellesia('')
      setLlojiShtreses('')
      setSiperfaqja('')
    } catch (err) {
      setGabimi(err.message)
    }
  }

  let fushatELlojit
  if (lloji === 'NENTOKESOR') {
    fushatELlojit = (
      <fieldset>
        <legend>Detajet e punimit nëntokësor</legend>
        <label>Lloji i instalimit</label>
        <input
          value={llojiInstalimit}
          onChange={(e) => setLlojiInstalimit(e.target.value)}
          placeholder="p.sh. gypa uji, kabllo elektrike"
        />
        <label>Thellësia (m) *</label>
        <input
          type="number"
          step="0.1"
          min="0.1"
          value={thellesia}
          onChange={(e) => setThellesia(e.target.value)}
          required
        />
      </fieldset>
    )
  } else {
    fushatELlojit = (
      <fieldset>
        <legend>Detajet e punimit sipërfaqësor</legend>
        <label>Lloji i shtresës</label>
        <input
          value={llojiShtreses}
          onChange={(e) => setLlojiShtreses(e.target.value)}
          placeholder="p.sh. asfalt, trotuar"
        />
        <label>Sipërfaqja (m²) *</label>
        <input
          type="number"
          step="0.1"
          min="0.1"
          value={siperfaqja}
          onChange={(e) => setSiperfaqja(e.target.value)}
          required
        />
      </fieldset>
    )
  }

  return (
    <form onSubmit={regjistro}>
      <h2>Regjistro punim</h2>

      <fieldset>
        <legend>Të dhënat e punimit</legend>

        <label>Përshkrimi *</label>
        <textarea
          rows="3"
          value={pershkrimi}
          onChange={(e) => setPershkrimi(e.target.value)}
          placeholder="p.sh. Zëvendësimi i gypave të ujit"
          required
        />

        <label>Lloji i punimit *</label>
        <select value={lloji} onChange={(e) => setLloji(e.target.value)}>
          <option value="NENTOKESOR">Nëntokësor</option>
          <option value="SIPERFAQESOR">Sipërfaqësor</option>
        </select>

        <label>Segmenti (ID) *</label>
        <input
          type="number"
          min="1"
          value={segmentId}
          onChange={(e) => setSegmentId(e.target.value)}
          required
        />
      </fieldset>

      <fieldset>
        <legend>Periudha</legend>

        <label>Data e fillimit *</label>
        <input
          type="date"
          value={dataFillimit}
          onChange={(e) => setDataFillimit(e.target.value)}
          required
        />

        <label>Data e përfundimit *</label>
        <input
          type="date"
          value={dataPerfundimit}
          onChange={(e) => setDataPerfundimit(e.target.value)}
          required
        />
      </fieldset>

      {fushatELlojit}

      <button type="submit" className="btn">Regjistro punimin</button>

      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>
    </form>
  )
}

export default FormaPunimit