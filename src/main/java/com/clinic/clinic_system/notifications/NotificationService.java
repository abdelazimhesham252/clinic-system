package com.clinic.clinic_system.notifications;

import com.clinic.clinic_system.AppLogger;
import org.apache.logging.log4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = AppLogger.getLogger(NotificationService.class);

    @Async
    public void sendAppointmentNotification(String patientName, String doctorName, String appointmentTime) {
        try {
            Thread.sleep(3000); // simulate delay

            logger.info("Notification sent to " + patientName +
                    " for appointment with Dr. " + doctorName + " at " + appointmentTime);



        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
