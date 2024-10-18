package com.example;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import spark.Request;
import spark.Response;
import spark.Spark;

import static spark.Spark.post;

public class Whatsapp {
    // Find your Account Sid and Token at twilio.com/console
    public static final String ACCOUNT_SID = "AC4e7d04be05b9610cdd6fe99a2b54746d";
    public static final String AUTH_TOKEN = "2aeb3ec91936c23e56404f92f5c097c4";

    public static void main(String[] args) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        // Define the message and recipients
        String Consent = "Reply with YES for consenting to fill out hours via text." +
                "This will allow you to fill out your hours worked by sending it to this number";
        String messageBody = "(job name) (hours worked) (steel hours)";
        String[] recipients = {
                "whatsapp:+17153389364"
                // Add more numbers as needed
        };

        // Send the message to each recipient

        for (String recipient : recipients) {
            Message message = Message.creator(
                    new PhoneNumber(recipient),
                    new PhoneNumber("whatsapp:+18554265084"), // Twilio sandbox number or your Twilio number
                    messageBody
            ).create();

            System.out.println("Message sent to " + recipient + " with SID: " + message.getSid());
        }

        // Start the Spark web server
        Spark.port(4567); // You can set the port number as needed

        // Define the endpoint to handle incoming messages
        post("/sms", (request, response) -> handleIncomingMessage(request, response));
    }

    // Method to handle incoming messages
    private static String handleIncomingMessage(Request request, Response response) {
        String from = request.queryParams("From");
        String body = request.queryParams("Body");

        System.out.println("Received message from " + from + ": " + body);

        // Process the incoming message here

        // Respond to the message (optional)
        Message message = Message.creator(
                new PhoneNumber(from),
                new PhoneNumber("whatsapp:+18554265084"), // Twilio sandbox number or your Twilio number
                "Thank you for your message!"
        ).create();

        System.out.println("Reply sent to " + from + " with SID: " + message.getSid());

        return "Message received";
    }
}
