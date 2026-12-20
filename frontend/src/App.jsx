import { useState } from 'react'
import Kycja from './perbashket/Kycja'
import FormaPunimit from './planifikimi/FormaPunimit'
import ListaPunimeve from './planifikimi/ListaPunimeve'
import Njoftimet from './koordinimi/Njoftimet'

import PaneliKoordinatorit from './koordinimi/PaneliKoordinatorit'
import Rregullat from './koordinimi/Rregullat'
import Perdoruesit from './perbashket/Perdoruesit'

function App() {
  const [perdoruesi, setPerdoruesi] = useState(JSON.parse(localStorage.getItem('perdoruesi')))
  const [faqja, setFaqja] = useState('punimet')

  function dil() {
    localStorage.removeItem('perdoruesi')
    setPerdoruesi(null)
    setFaqja('punimet')
  }

  if (perdoruesi === null) {
    return <Kycja onKycja={setPerdoruesi} />
  }

  let content
  if (faqja === 'punimet') {
    content = <ListaPunimeve />
  } else if (faqja === 'regjistro') {
    content = <FormaPunimit />
  } else if (faqja === 'njoftimet') {
    content = <Njoftimet />
  } else if (faqja === 'paneli') {
    content = <PaneliKoordinatorit />
  } else if (faqja === 'rregullat') {
    content = <Rregullat />
  }

  if (perdoruesi.roli === 'ADMIN') {
    content = <Perdoruesit />
  }

  let klasaPunimet = ''
  let klasaRegjistro = ''
  let klasaNjoftimet = ''
  if (faqja === 'punimet') {
    klasaPunimet = 'aktiv'
  }
  if (faqja === 'regjistro') {
    klasaRegjistro = 'aktiv'
  }
  if (faqja === 'njoftimet') {
    klasaNjoftimet = 'aktiv'
  }

  let klasaPaneli = ''
  if (faqja === 'paneli') {
    klasaPaneli = 'aktiv'
  }

  let klasaRregullat = ''
  if (faqja === 'rregullat') {
    klasaRregullat = 'aktiv'
  }

  let menyja
  if (perdoruesi.roli === 'INSTITUCION') {
    menyja = (
      <div>
        <button className={klasaPunimet} onClick={() => setFaqja('punimet')}>Punimet</button>
        <button className={klasaRegjistro} onClick={() => setFaqja('regjistro')}>Regjistro punim</button>
        <button className={klasaNjoftimet} onClick={() => setFaqja('njoftimet')}>Njoftimet</button>
      </div>
    )
  } else if (perdoruesi.roli === 'KOORDINATOR') {
    menyja = (
      <div>
        <button className={klasaPaneli} onClick={() => setFaqja('paneli')}>Paneli i koordinatorit</button>
        <button className={klasaPunimet} onClick={() => setFaqja('punimet')}>Punimet</button>
        <button className={klasaRregullat} onClick={() => setFaqja('rregullat')}>Rregullat</button>
      </div>
    )
   } else {
    menyja = (
      <div>
        <button className="aktiv">Përdoruesit</button>
      </div>
    )
  }

  return (
    <div className="faqja">
      <header className="header">
        <div className="perdoruesi">
          <span>{perdoruesi.email}</span>
          <button onClick={dil}>Dil</button>
        </div>
        <img src="/images/logo-bardhe.png" alt="eInfra" className="logo" />
        <p>Sistemi për koordinimin e punimeve infrastrukturore</p>
      </header>

      <nav className="nav">
        {menyja}
      </nav>

      <main className="content">
        {content}
      </main>

      <footer className="footer">
        eInfra · Dizajni i Sistemit të Softuerit · Kolegji UBT, 2026
      </footer>
    </div>
  )
}

export default App