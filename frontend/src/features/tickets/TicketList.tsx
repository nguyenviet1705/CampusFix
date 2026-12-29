import { useEffect, useState } from 'react'
import { fetchTickets, type Ticket } from '../../services/tickets'

type TicketListState =
  | { status: 'loading' }
  | { status: 'ready'; tickets: Ticket[] }
  | { status: 'error' }

export function TicketList() {
  const [state, setState] = useState<TicketListState>({ status: 'loading' })

  useEffect(() => {
    const controller = new AbortController()
    fetchTickets(controller.signal).then(
      (tickets) => {
        if (!controller.signal.aborted) setState({ status: 'ready', tickets })
      },
      () => {
        if (!controller.signal.aborted) setState({ status: 'error' })
      },
    )
    return () => controller.abort()
  }, [])

  if (state.status === 'loading') return <p role="status">Đang tải danh sách phiếu…</p>
  if (state.status === 'error') return <p role="alert">Không tải được danh sách phiếu.</p>
  if (state.tickets.length === 0) return <p>Chưa có phiếu sửa chữa.</p>

  return (
    <table>
      <thead>
        <tr><th scope="col">Mã phiếu</th><th scope="col">Phòng</th><th scope="col">Trạng thái</th></tr>
      </thead>
      <tbody>
        {state.tickets.map((ticket) => (
          <tr key={ticket.id}>
            <td>{ticket.id}</td>
            <td>{ticket.roomCode}</td>
            <td>{ticket.status}</td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}
