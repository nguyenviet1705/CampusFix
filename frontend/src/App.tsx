import { BrowserRouter, Route, Routes } from 'react-router-dom'
import { TicketList } from './features/tickets/TicketList'

export default function App() {
  return (
    <BrowserRouter>
      <main>
        <Routes>
          <Route path="/" element={
            <>
              <h1>CampusFix</h1>
              <section aria-labelledby="tickets-heading">
                <h2 id="tickets-heading">Phiếu sửa chữa</h2>
                <TicketList />
              </section>
            </>
          } />
        </Routes>
      </main>
    </BrowserRouter>
  )
}
