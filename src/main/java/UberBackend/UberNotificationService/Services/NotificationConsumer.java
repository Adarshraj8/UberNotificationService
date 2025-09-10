package UberBackend.UberNotificationService.Services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import UberBackend.UberNotificationService.Dto.BookingConfirmedEvent;

@Service
public class NotificationConsumer {

    private final ObjectMapper objectMapper;
    private final BookingConfirmedPush bookingConfirmedPush;
    public NotificationConsumer(ObjectMapper objectMapper,
    		BookingConfirmedPush bookingConfirmedPush) {
        this.objectMapper = objectMapper;
        this.bookingConfirmedPush=bookingConfirmedPush;
    }

    @KafkaListener(topics = "booking-confirmed-topic", groupId = "group-notification")
    public void listen(String message) {
        try {
            BookingConfirmedEvent event = objectMapper.readValue(message, BookingConfirmedEvent.class);

            // Simulate notification
            String notification = String.format(
                "Hey Passenger %d, your booking #%d is confirmed. Driver %s (ID %d) is on the way 🚗",
                event.getPassengerId(), event.getBookingId(),
                event.getDriverName(), event.getDriverId()
            );

            System.out.println("📩 Sending notification: " + notification);

            // TODO: integrate with SMS, email, or push notification service

            // Push via WebSocket
            bookingConfirmedPush.notifyPassenger(event);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
