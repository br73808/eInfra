import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'

function ListaPunimeve() {
  const [punimet, setPunimet] = useState([])
  const [gabimi, setGabimi] = useState('')

  useEffect(() => {
    async function ngarko() {
      try {
        const teDhenat = await thirrApi('/punimet')
        setPunimet(teDhenat)
      } catch (err) {
        setGabimi(err.message)
      }
    }
    ngarko()
  }, [])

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
                <span className={'statusi ' + punimi.statusi}>{punimi.statusi}</span>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    )
  }

  return (
    <div>
      <h2>Punimet</h2>
      <p className="error">{gabimi}</p>
      {tabela}
    </div>
  )
}

export default ListaPunimeve