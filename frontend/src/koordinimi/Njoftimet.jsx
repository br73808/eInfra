import { useState, useEffect } from 'react'
import { thirrApi } from '../perbashket/api'

function Njoftimet() {
  const [njoftimet, setNjoftimet] = useState([])
  const [gabimi, setGabimi] = useState('')

  async function ngarko() {
    try {
      const teDhenat = await thirrApi('/njoftimet')
      setNjoftimet(teDhenat)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  useEffect(() => {
    ngarko()
  }, [])

  async function shenoTeLexuar(id) {
    try {
      await thirrApi('/njoftimet/' + id + '/lexuar', { method: 'PATCH' })
      ngarko()
    } catch (err) {
      setGabimi(err.message)
    }
  }

  let lista
  if (njoftimet.length === 0) {
    lista = <p>Nuk ka njoftime.</p>
  } else {
    lista = (
      <div>
        {njoftimet.map((njoftimi) => {
          let klasa = 'njoftim'
          let butoni = null
          if (!njoftimi.elexuar) {
            klasa = 'njoftim i-palexuar'
            butoni = (
              <button className="btn" onClick={() => shenoTeLexuar(njoftimi.id)}>
                Shëno si të lexuar
              </button>
            )
          }

          return (
            <div key={njoftimi.id} className={klasa}>
              <p>{njoftimi.mesazhi}</p>
              <small>{njoftimi.dataDergimit}</small>
              {butoni}
            </div>
          )
        })}
      </div>
    )
  }

  return (
    <div>
      <h2>Njoftimet</h2>
      <p className="error">{gabimi}</p>
      {lista}
    </div>
  )
}

export default Njoftimet