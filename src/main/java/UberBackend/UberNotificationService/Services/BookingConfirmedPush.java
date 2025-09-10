package UberBackend.UberNotificationService.Services;

import java.util.Map;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import UberBackend.UberNotificationService.Dto.BookingConfirmedEvent;

//In your Notification/Socket service
@Service
public class BookingConfirmedPush {

 private final SimpMessagingTemplate messagingTemplate;

 public BookingConfirmedPush(SimpMessagingTemplate messagingTemplate) {
     this.messagingTemplate = messagingTemplate;
 }

 // Called from your Kafka consumer after parsing BookingConfirmedEvent
 public void notifyPassenger(BookingConfirmedEvent event) {
     // Topic per passenger
     String destination = "/topic/passenger/" + event.getPassengerId() + "/booking";

     // Build payload for UI
     Map<String, Object> payload = Map.of(
         "bookingId", event.getBookingId(),
         "status", event.getStatus(),          // e.g., "SCHEDULED"
         "driverName", event.getDriverName(),  // e.g., "Rahul"
         "driverId", event.getDriverId(),
         "message", "Your booking is confirmed. Driver " + event.getDriverName() + " is on the way!"
     );

     messagingTemplate.convertAndSend(destination, payload);
     System.out.println("📤 WS pushed to " + destination + " -> " + payload);
 }
}

