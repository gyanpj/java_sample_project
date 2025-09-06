'use client'
import { useEffect, useState } from 'react'
const API = process.env.NEXT_PUBLIC_API_BASE

export default function Applications(){
  const [apps, setApps] = useState([])
  const [form, setForm] = useState({ name:'', environment:'dev', runtime:'java17', region:'us-west-2', datasetSensitivity:'PUBLIC', components:'' })

  const load = async () => setApps(await (await fetch(`${API}/apps`)).json())
  useEffect(()=>{ load() }, [])

  const submit = async (e) => {
    e.preventDefault()
    const payload = { ...form, components: form.components.split(',').map(s=>s.trim()).filter(Boolean) }
    await fetch(`${API}/apps`, { method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify(payload) })
    setForm({ name:'', environment:'dev', runtime:'java17', region:'us-west-2', datasetSensitivity:'PUBLIC', components:'' })
    load()
  }

  return (
    <div>
      <h1>Applications</h1>
      <form onSubmit={submit} style={{ display:'grid', gap:8, maxWidth:600 }}>
        <input placeholder="Name" value={form.name} onChange={e=>setForm({...form, name:e.target.value})} required/>
        <input placeholder="Environment (dev/staging/prod)" value={form.environment} onChange={e=>setForm({...form, environment:e.target.value})}/>
        <input placeholder="Runtime (java17, node20, python...)" value={form.runtime} onChange={e=>setForm({...form, runtime:e.target.value})}/>
        <input placeholder="Region" value={form.region} onChange={e=>setForm({...form, region:e.target.value})}/>
        <select value={form.datasetSensitivity} onChange={e=>setForm({...form, datasetSensitivity:e.target.value})}>
          <option>PUBLIC</option><option>INTERNAL</option><option>CONFIDENTIAL</option><option>RESTRICTED</option>
        </select>
        <input placeholder="Components (comma-separated)" value={form.components} onChange={e=>setForm({...form, components:e.target.value})}/>
        <button type="submit">Create</button>
      </form>
      <table style={{ marginTop:16, width:'100%', borderCollapse:'collapse' }}>
        <thead><tr><th>Name</th><th>Env</th><th>Runtime</th><th>Sensitivity</th><th>Components</th></tr></thead>
        <tbody>
          {apps.map(a=>(
            <tr key={a.id} style={{ borderTop:'1px solid #eee' }}>
              <td>{a.name}</td><td>{a.environment}</td><td>{a.runtime}</td><td>{a.datasetSensitivity}</td><td>{(a.components||[]).join(', ')}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
