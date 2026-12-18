import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'
import FormaPunimit from './FormaPunimit' 

function ListaPunimeve() {
  const [punimet, setPunimet] = useState([])
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')
  const [neNdryshim, setNeNdryshim] = useState(null)

  const perdoruesi = JSON.parse(localStorage.getItem('perdoruesi'))

  async function ngarko() {
    try {
      const teDhenat = await thirrApi('/punimet')
      setPunimet(teDhenat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  useEffect(() => {
    ngarko()
  }, [])

  async function dergo(id) {
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/punimet/' + id + '/dergo', { method: 'POST' })
      setMesazhi('Punimi ' + id + ' u dërgua për aprovim.')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  async function perfundo(id) {
    setMesazhi('')
    setGabimi('')
    try {
      await thirrApi('/punimet/' + id + '/perfundo', { method: 'POST' })
      setMesazhi('Punimi ' + id + ' u shënua i përfunduar.')
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

    function mbyllNdryshimin() {
    setNeNdryshim(null)
    ngarko()
  }

  if (neNdryshim !== null) {
    return <FormaPunimit punimi={neNdryshim} onMbyll={mbyllNdryshimin} />
  }

  let titulli = 'Punimet e mia'
  if (perdoruesi.roli === 'KOORDINATOR') {
    titulli = 'Të gjitha punimet'
  }

    let draft = 0
  let teDerguara = 0
  let teAprovuara = 0
  let teRefuzuara = 0
  let tePerfunduara = 0
  for (const punimi of punimet) {
    if (punimi.statusi === 'DRAFT') {
      draft = draft + 1
    }
    if (punimi.statusi === 'I_DERGUAR') {
      teDerguara = teDerguara + 1
    }
    if (punimi.statusi === 'I_APROVUAR') {
      teAprovuara = teAprovuara + 1
    }
    if (punimi.statusi === 'I_REFUZUAR') {
      teRefuzuara = teRefuzuara + 1
    }
    if (punimi.statusi === 'PERFUNDUAR') {
      tePerfunduara = tePerfunduara + 1
    }
  }

  let tabela
  if (punimet.length === 0) {
    tabela = <p>Nuk ka punime të regjistruara.</p>
  } else {
    tabela = (
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Përshkrimi</th>
            <th>Lloji</th>
            <th>Segmenti</th>
            <th>Fillimi</th>
            <th>Përfundimi</th>
            <th>Statusi</th>
            <th>Veprimi</th>
          </tr>
        </thead>
        <tbody>
          {punimet.map((punimi) => {
            let veprimi = null
            if (perdoruesi.roli === 'INSTITUCION' && punimi.statusi === 'DRAFT') {
              veprimi = (
                <button className="btn btn-tabele" onClick={() => dergo(punimi.id)}>
                  Dërgo
                </button>
              )
            }
            if (perdoruesi.roli === 'INSTITUCION' && punimi.statusi === 'I_APROVUAR') {
              veprimi = (
                <button className="btn btn-tabele" onClick={() => perfundo(punimi.id)}>
                  Përfundo
                </button>
              )
            }
            if (perdoruesi.roli === 'INSTITUCION' && punimi.statusi === 'I_REFUZUAR') {
              veprimi = (
                <button className="btn btn-tabele" onClick={() => setNeNdryshim(punimi)}>
                  Ndrysho
                </button>
              )
            }

            return (
              <tr key={punimi.id}>
                <td>{punimi.id}</td>
                <td>{punimi.pershkrimi}</td>
                <td>{punimi.lloji}</td>
                <td>{punimi.segmentId}</td>
                <td>{punimi.dataFillimit}</td>
                <td>{punimi.dataPerfundimit}</td>
                <td>
                  <span className={'statusi ' + punimi.statusi}>{punimi.statusi}</span>
                </td>
                <td>{veprimi}</td>
              </tr>
            )
          })}
        </tbody>
      </table>
    )
  }

  return (
    <div>
      <h2>{titulli}</h2>
      <p className="success">{mesazhi}</p>
      <p className="error">{gabimi}</p>
            <div className="kartelat">
        <div className="kartela kartela-draft">
          <span className="numri">{draft}</span>
          <span>Draft</span>
        </div>
        <div className="kartela kartela-derguar">
          <span className="numri">{teDerguara}</span>
          <span>Të dërguara</span>
        </div>
        <div className="kartela kartela-aprovuar">
          <span className="numri">{teAprovuara}</span>
          <span>Të aprovuara</span>
        </div>
        <div className="kartela kartela-refuzuar">
          <span className="numri">{teRefuzuara}</span>
          <span>Të refuzuara</span>
        </div>
        <div className="kartela kartela-perfunduar">
          <span className="numri">{tePerfunduara}</span>
          <span>Të përfunduara</span>
        </div>
      </div>
      {tabela}
    </div>
  )
}

export default ListaPunimeve