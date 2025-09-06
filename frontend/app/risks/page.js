'use client'
import { useEffect, useState } from 'react'
const API = process.env.NEXT_PUBLIC_API_BASE

export default function Risks(){
  const [cves, setCves] = useState([])
  const [apps, setApps] = useState([])
  const [risks, setRisks] = useState([])
  const [riskTarget, setRiskTarget] = useState({ cveId:'', appId:'' })

  const loadAll = async () => {
    const [c,a,r] = await Promise.all([
      fetch(`${API}/cves`).then(r=>r.json()),
      fetch(`${API}/apps`).then(r=>r.json()),
      fetch(`${API}/risks`).then(r=>r.json())
    ])
    setCves(c); setApps(a); setRisks(r)
  }
  useEffect(()=>{ loadAll() }, [])

  const assess = async (e) => {
    e.preventDefault()
    await fetch(`${API}/risks/assess`, { method:'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify({ cveId:Number(riskTarget.cveId), appId:Number(riskTarget.appId) }) })
    setRiskTarget({ cveId:'', appId:'' })
    loadAll()
  }

  const patch = async (riskId) => {
    await fetch(`${API}/patches`, { method:'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify({ riskId }) })
    loadAll()
  }

  return (
    <div>
      <h1>Risks</h1>
      <form onSubmit={assess} style={{ display:'flex', gap:8, alignItems:'center' }}>
        <select value={riskTarget.cveId} onChange={e=>setRiskTarget({...riskTarget, cveId:e.target.value})}>
          <option value="">Select CVE</option>
          {cves.map(c => <option key={c.id} value={c.id}>{c.cveId}</option>)}
        </select>
        <select value={riskTarget.appId} onChange={e=>setRiskTarget({...riskTarget, appId:e.target.value})}>
          <option value="">Select App</option>
          {apps.map(a => <option key={a.id} value={a.id}>{a.name}</option>)}
        </select>
        <button type="submit">Assess</button>
      </form>

      <table style={{ marginTop:16, width:'100%', borderCollapse:'collapse' }}>
        <thead><tr><th>CVE</th><th>App</th><th>Score</th><th>Rationale</th><th>Patch</th></tr></thead>
        <tbody>
          {risks.map(r=>(
            <tr key={r.id} style={{ borderTop:'1px solid #eee' }}>
              <td>{r.cve?.cveId}</td>
              <td>{r.app?.name}</td>
              <td>{r.riskScore.toFixed(1)}</td>
              <td>{r.rationale}</td>
              <td><button onClick={()=>patch(r.id)}>Request Patch</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
