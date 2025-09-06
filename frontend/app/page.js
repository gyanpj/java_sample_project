async function fetchJSON(path) {
  const res = await fetch(`${process.env.NEXT_PUBLIC_API_BASE}${path}`, { cache: 'no-store' });
  return res.json();
}

export default async function Page() {
  const [cves, apps, risks, patches] = await Promise.all([
    fetchJSON('/cves'),
    fetchJSON('/apps'),
    fetchJSON('/risks'),
    fetchJSON('/patches')
  ]);
  return (
    <div>
      <h1>Dashboard</h1>
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: 12 }}>
        <Card title="CVEs" count={cves.length} />
        <Card title="Apps" count={apps.length} />
        <Card title="Risks" count={risks.length} />
        <Card title="Patches" count={patches.length} />
      </div>
      <p style={{ marginTop: 16 }}>Seed data is loaded. Use the tabs to create CVEs, apps, assess risk, and initiate patch requests.</p>
    </div>
  );
}

function Card({ title, count }){
  return (
    <div style={{ border: '1px solid #ddd', borderRadius: 8, padding: 16 }}>
      <div style={{ fontSize: 14, color: '#666' }}>{title}</div>
      <div style={{ fontSize: 28, fontWeight: 700 }}>{count}</div>
    </div>
  );
}
