'use client'
import { useEffect, useState } from 'react'

const API = process.env.NEXT_PUBLIC_API_BASE

export default function CVEs(){
  const [cves, setCves] = useState([])
  const [form, setForm] = useState({ cveId:'', cvss:'', description:'', affectedProduct:'', knownExploited:false })

  const load = async () => setCves(await (await fetch(`${API}/cves`)).json())
  useEffect(()=>{ load() }, [])

  const submit = async (e) => {
    e.preventDefault()
    await fetch(`${API}/cves`, { method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({ ...form, cvss: parseFloat(form.cvss) }) })
    setForm({ cveId:'', cvss:'', description:'', affectedProduct:'', knownExploited:false })
    load()
  }

  return (
    <div>
      <h1>CVEs</h1>
      <form onSubmit={submit} style={{ display:'grid', gap:8, maxWidth:600 }}>
        <input placeholder="CVE-YYYY-NNNN" value={form.cveId} onChange={e=>setForm({...form, cveId:e.target.value})} required/>
        <input placeholder="CVSS (0-10)" value={form.cvss} onChange={e=>setForm({...form, cvss:e.target.value})} required/>
        <input placeholder="Affected Product (openssl, linux...)" value={form.affectedProduct} onChange={e=>setForm({...form, affectedProduct:e.target.value})}/>
        <textarea placeholder="Description" value={form.description} onChange={e=>setForm({...form, description:e.target.value})}/>
        <label><input type="checkbox" checked={form.knownExploited} onChange={e=>setForm({...form, knownExploited:e.target.checked})}/> Known Exploited</label>
        <button type="submit">Create</button>
      </form>
      <table style={{ marginTop:16, width:'100%', borderCollapse:'collapse' }}>
        <thead><tr><th>ID</th><th>CVSS</th><th>Product</th><th>KEV</th><th>Description</th></tr></thead>
        <tbody>
          {cves.map(c=>(
            <tr key={c.id} style={{ borderTop:'1px solid #eee' }}>
              <td>{c.cveId}</td><td>{c.cvss}</td><td>{c.affectedProduct}</td><td>{String(c.knownExploited)}</td><td>{c.description}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
