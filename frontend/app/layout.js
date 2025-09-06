export default function RootLayout({ children }) {
  return (
    <html lang="en">
      <body style={{ fontFamily: 'system-ui', margin: 0 }}>
        <div style={{ display: 'flex', minHeight: '100vh' }}>
          <aside style={{ width: 240, padding: 16, borderRight: '1px solid #ddd' }}>
            <h2>KeyKnox Risk</h2>
            <nav style={{ display: 'flex', flexDirection: 'column', gap: 8 }}>
              <a href="/">Dashboard</a>
              <a href="/cves">CVEs</a>
              <a href="/applications">Applications</a>
              <a href="/risks">Risks</a>
            </nav>
          </aside>
          <main style={{ flex: 1, padding: 24 }}>{children}</main>
        </div>
      </body>
    </html>
  );
}
