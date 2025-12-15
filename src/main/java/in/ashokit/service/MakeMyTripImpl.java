package in.ashokit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;
@Service
public class MakeMyTripImpl implements MakeMyTripService {

	private String Book_Ticket_Url = "http://localhost:8080/ticket";

	private String Get_Ticket_Url = "http://localhost:8080/ticket/{ticketNum}";

	@Override
	public Ticket bookTicket(Passenger passenger) {
		RestTemplate rt = new RestTemplate();
		ResponseEntity<Ticket> responseEntity = rt.postForEntity(Book_Ticket_Url, passenger, Ticket.class);

		Ticket ticket = responseEntity.getBody();
		return ticket;
	}

	@Override
	public Ticket geTicket(Integer ticketNum) {
		RestTemplate rt = new RestTemplate();
		ResponseEntity<Ticket> responseEntity = rt.getForEntity(Get_Ticket_Url, Ticket.class, ticketNum);

		Ticket ticket = responseEntity.getBody();

		return ticket;
	}

}
