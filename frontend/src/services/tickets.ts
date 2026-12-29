import axios from 'axios'

export interface Ticket {
  id: number
  roomCode: string
  status: string
}

export async function fetchTickets(signal: AbortSignal): Promise<Ticket[]> {
  const response = await axios.get<Ticket[]>('/api/v1/tickets', { signal })
  return response.data
}
