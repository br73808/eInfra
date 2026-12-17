import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'

function ListaPunimeve() {
  const [punimet, setPunimet] = useState([])
  const [mesazhi, setMesazhi] = useState('')
  const [gabimi, setGabimi] = useState('')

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

  let titulli = 'Punimet e mia'
  if (perdoruesi.roli === 'KOORDINATOR') {
    titulli = 'Të gjitha punimet'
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
      {tabela}
    </div>
  )
}

export default ListaPunimeve