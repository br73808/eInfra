import { useState } from 'react'
import { thirrApi } from '../perbashket/api'

function FormaPunimit({ punimi, onMbyll }) {
  let fillestar = {
    pershkrimi: '',
    lloji: 'NENTOKESOR',
    segmentId: '',
    dataFillimit: '',
    dataPerfundimit: '',
    llojiInstalimit: '',
    thellesia: '',
    llojiShtreses: '',
    siperfaqja: '',
  }
  if (punimi) {
    fillestar = punimi
  }

  const [pershkrimi, setPershkrimi] = useState(fillestar.pershkrimi || '')
  const [lloji, setLloji] = useState(fillestar.lloji)
  const [segmentId, setSegmentId] = useState(fillestar.segmentId || '')
  const [dataFillimit, setDataFillimit] = useState(fillestar.dataFillimit || '')
  const [dataPerfundimit, setDataPerfundimit] = useState(fillestar.dataPerfundimit || '')
  const [llojiInstalimit, setLlojiInstalimit] = useState(fillestar.llojiInstalimit || '')
  const [thellesia, setThellesia] = useState(fillestar.thellesia || '')
  const [llojiShtreses, setLlojiShtreses] = useState(fillestar.llojiShtreses || '')
  const [siperfaqja, setSiperfaqja] = useState(fillestar.siperfaqja || '')
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')

  async function ruaj(e) {
    e.preventDefault()
    setMesazhi('')
    setGabimi('')

    if (dataFillimit > dataPerfundimit) {
      setGabimi('Data e fillimit duhet të jetë para datës së përfundimit.')
      return
    }

    const teDhenat = {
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
      if (punimi) {
        await thirrApi('/punimet/' + punimi.id, {
          method: 'PUT',
          body: JSON.stringify(teDhenat),
        })
        onMbyll()
      } else {
        await thirrApi('/punimet', {
          method: 'POST',
          body: JSON.stringify(teDhenat),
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
      }
    } catch (err) {
      setGabimi(err.message)
    }
  }

  let titulli = 'Regjistro punim'
  let tekstiButonit = 'Regjistro punimin'
  let llojiIPandryshueshem = false
  let butoniAnulo = null
  if (punimi) {
    titulli = 'Ndrysho punimin ' + punimi.id
    tekstiButonit = 'Ruaj ndryshimet'
    llojiIPandryshueshem = true
    butoniAnulo = (
      <button type="button" className="btn btn-anulo" onClick={onMbyll}>Anulo</button>
    )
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
    <form onSubmit={ruaj}>
      <h2>{titulli}</h2>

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
        <select
          value={lloji}
          onChange={(e) => setLloji(e.target.value)}
          disabled={llojiIPandryshueshem}
        >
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

      <button type="submit" className="btn">{tekstiButonit}</button>
      {butoniAnulo}

      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>
    </form>
  )
}

export default FormaPunimit