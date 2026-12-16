import {useState} from 'react'
import FormaPunimit from './planifikimi/FormaPunimit' 
import ListaPunimeve from './planifikimi/ListaPunimeve'


function App() {
  const [faqja, setFaqja] = useState('punimet')

  let content
  if (faqja === 'punimet'){
    content = <p>ListaPunimeve</p>
  } else {
    content = <FormaPunimit/>
  }

  return (
    <div>
      <header className="header">
       <h1>eInfra</h1>
       <p>Sistemi për koordinimin e punimeve infrastrukturore</p>
      </header>

      <nav className="nav">
        <button onClick={() => setFaqja('punimet')}>Punimet</button>
        <button onClick={() => setFaqja('regjistro')}>Regjistro punim</button>
      </nav>

      <main className="content">
        {content}
      </main>
    
    </div>
  )
}

export default App