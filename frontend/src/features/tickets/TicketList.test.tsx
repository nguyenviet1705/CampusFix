// @vitest-environment jsdom
import '@testing-library/jest-dom/vitest'
import { cleanup, render, screen } from '@testing-library/react'
import { afterEach, expect, it, vi } from 'vitest'
import { fetchTickets } from '../../services/tickets'
import { TicketList } from './TicketList'

vi.mock('../../services/tickets')

afterEach(() => {
  cleanup()
  vi.resetAllMocks()
})

it('renders ticket data returned by the API', async () => {
  vi.mocked(fetchTickets).mockResolvedValue([{ id: 1, roomCode: 'A-101', status: 'PENDING' }])

  render(<TicketList />)

  expect(screen.getByRole('status')).toBeInTheDocument()
  expect(await screen.findByRole('cell', { name: 'A-101' })).toBeInTheDocument()
  expect(screen.getByRole('cell', { name: 'PENDING' })).toBeInTheDocument()
})

it('shows an error when the API request fails', async () => {
  vi.mocked(fetchTickets).mockRejectedValue(new Error('Request failed'))

  render(<TicketList />)

  expect(await screen.findByRole('alert')).toHaveTextContent('Không tải được danh sách phiếu.')
})
