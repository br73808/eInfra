import { useState } from 'react'
import { thirrApi } from './api'

function Kycja({ onKycja }) {
  const [email, setEmail] = useState('')
  const [fjalekalimi, setFjalekalimi] = useState('')
  const [gabimi, setGabimi] = useState('')

  async function kycu(e) {
    e.preventDefault()
    setGabimi('')

    try {
      const perdoruesi = await thirrApi('/kycja', {
        method: 'POST',
        body: JSON.stringify({ email: email, fjalekalimi: fjalekalimi }),
      })
      localStorage.setItem('perdoruesi', JSON.stringify(perdoruesi))
      onKycja(perdoruesi)
    } catch (err) {
      setGabimi(err.message)
    }
  }

  return (
    <div className="faqja">
    <div className="kycja">
            <img src="/images/logo.png" alt="eInfra" className="kycja-logo" />
      <p>Sistemi për koordinimin e punimeve infrastrukturore</p>

      <form onSubmit={kycu}>
        <label>Email</label>
        <input
          type="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <label>Fjalëkalimi</label>
        <input
          type="password"
          value={fjalekalimi}
          onChange={(e) => setFjalekalimi(e.target.value)}
          required
        />

        <button type="submit" className="btn">Kyçu</button>
        <p className="error">{gabimi}</p>
        <p className="shenim">Llogaritë e institucioneve dhe të koordinatorëve krijohen nga administratori i sistemit.</p>
      </form>
    </div>

          <footer className="footer footer-kycja">
        eInfra · Dizajni i Sistemit të Softuerit · Kolegji UBT, 2026
      </footer>
    </div>
  )
}

export default Kycja