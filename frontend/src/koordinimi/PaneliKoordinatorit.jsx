import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'

function PaneliKoordinatorit() {
  const [punimet, setPunimet] = useState([])
  const [zgjedhuri, setZgjedhuri] = useState(null)
  const [konfliktet, setKonfliktet] = useState([])
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')
  const [arsyeja, setArsyeja] = useState('')

  async function ngarko() {
    try {
      const teDhenat = await thirrApi('/punimet')
      const teDerguarat = []
      for (const punimi of teDhenat) {
        if (punimi.statusi === 'I_DERGUAR') {
          teDerguarat.push(punimi)
        }
      }
      setPunimet(teDerguarat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  useEffect(() => {
    ngarko()
  }, [])

  async function shqyrto(punimi) {
    setMesazhi('')
    setGabimi('')
    try {
      const teDhenat = await thirrApi('/koordinimi/punimet/' + punimi.id + '/shqyrto', { method: 'POST' })
      setZgjedhuri(punimi)
      setKonfliktet(teDhenat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  async function hap(konflikti) {
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/koordinimi/konfliktet/' + konflikti.id + '/hap', { method: 'POST' })
      shqyrto(zgjedhuri)
    } catch (err) {
      setGabimi(err.message)
    }
  }

    async function aprovo() {
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/koordinimi/punimet/' + zgjedhuri.id + '/aprovo', { method: 'POST' })
      setMesazhi('Punimi ' + zgjedhuri.id + ' u aprovua.')
      setZgjedhuri(null)
      setKonfliktet([])
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  async function refuzo() {
    setMesazhi('')
    setGabimi('')
    if (arsyeja.trim() === '') {
      setGabimi('Shkruani arsyen e refuzimit.')
      return
    }
    try {
      await thirrApi('/koordinimi/punimet/' + zgjedhuri.id + '/refuzo', {
        method: 'POST',
        body: arsyeja,
      })
      setMesazhi('Punimi ' + zgjedhuri.id + ' u refuzua.')
      setZgjedhuri(null)
      setKonfliktet([])
      setArsyeja('')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  let tabelaPunimeve
  if (punimet.length === 0) {
    tabelaPunimeve = <p>Nuk ka punime që presin shqyrtim.</p>
  } else {
    tabelaPunimeve = (
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Përshkrimi</th>
            <th>Lloji</th>
            <th>Segmenti</th>
            <th>Fillimi</th>
            <th>Përfundimi</th>
            <th>Veprimi</th>
          </tr>
        </thead>
        <tbody>
          {punimet.map((punimi) => (
            <tr key={punimi.id}>
              <td>{punimi.id}</td>
              <td>{punimi.pershkrimi}</td>
              <td>{punimi.lloji}</td>
              <td>{punimi.segmentId}</td>
              <td>{punimi.dataFillimit}</td>
              <td>{punimi.dataPerfundimit}</td>
              <td>
                <button className="btn btn-tabele" onClick={() => shqyrto(punimi)}>
                  Shqyrto
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    )
  }

  let shqyrtimi = null
  if (zgjedhuri !== null) {
    let tabelaKonflikteve
    if (konfliktet.length === 0) {
      tabelaKonflikteve = <p>Nuk u gjet asnjë konflikt për këtë punim.</p>
    } else {
      tabelaKonflikteve = (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Punimet</th>
              <th>Zbuluar më</th>
              <th>Rregulli</th>
              <th>Radha e propozuar</th>
              <th>Statusi</th>
              <th>Veprimi</th>
            </tr>
          </thead>
          <tbody>
            {konfliktet.map((konflikti) => {
              let veprimi = null
              if (konflikti.statusi === 'I_ZBULUAR') {
                veprimi = (
                  <button className="btn btn-tabele" onClick={() => hap(konflikti)}>
                    Hap
                  </button>
                )
              }

              return (
                <tr key={konflikti.id}>
                  <td>{konflikti.id}</td>
                  <td>{konflikti.punimIds.join(', ')}</td>
                  <td>{konflikti.dataZbulimit}</td>
                  <td>{konflikti.rregulli}</td>
                  <td>{konflikti.radhitjaPropozuar}</td>
                  <td>
                    <span className={'statusi ' + konflikti.statusi}>{konflikti.statusi}</span>
                  </td>
                  <td>{veprimi}</td>
                </tr>
              )
            })}
          </tbody>
        </table>
      )
    }

        let tePahapura = 0
    for (const konflikti of konfliktet) {
      if (konflikti.statusi === 'I_ZBULUAR') {
        tePahapura = tePahapura + 1
      }
    }

    let paralajmerimi = null
    let vendimiIBllokuar = false
    if (tePahapura > 0) {
      paralajmerimi = (
        <p className="error">
          Ka {tePahapura} konflikt(e) të pahapura. Hapini para se të aprovoni ose refuzoni punimin.
        </p>
      )
      vendimiIBllokuar = true
    }

    shqyrtimi = (
      <div className="shqyrtimi">
        <h3>Shqyrtimi i punimit {zgjedhuri.id}: {zgjedhuri.pershkrimi}</h3>
        {tabelaKonflikteve}
        
        <div className="vendimi">
          <h3>Vendimi</h3>
          {paralajmerimi}
          <button className="btn" onClick={aprovo} disabled={vendimiIBllokuar}>Aprovo</button>

          <label>Arsyeja e refuzimit</label>
          <textarea
            rows="2"
            value={arsyeja}
            onChange={(e) => setArsyeja(e.target.value)}
            placeholder="p.sh. Datat përplasen me punimet e ujësjellësit"
          />
           <button className="btn btn-refuzo" onClick={refuzo} disabled={vendimiIBllokuar}>Refuzo</button>
        </div>
      </div>
    )
  }

  return (
    <div>
      <h2>Paneli i koordinatorit</h2>
      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>
      <h3>Punimet e dërguara</h3>
      {tabelaPunimeve}
      {shqyrtimi}
    </div>
  )
}

export default PaneliKoordinatorit