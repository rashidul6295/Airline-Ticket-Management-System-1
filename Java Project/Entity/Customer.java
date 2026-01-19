package Entity;

import java.lang.*;
import java.io.*;
import javax.swing.*;

public class Customer {
    // Variable for ticket booking
    private String flightId, customerName, date, departureTime, arrivalTime, flightClass, seat, price, source,
            destination;

    private File file;
    private FileWriter fwriter;

    public Customer() {
    }

    // Constractor for Ticket
    public Customer(String flightId, String customerName, String date, String departureTime,
            String arrivalTime, String source, String destination,
            String flightClass, String seat, String price) {
        this.flightId = flightId;
        this.customerName = customerName;
        this.date = date;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.source = source;
        this.destination = destination;
        this.flightClass = flightClass;
        this.seat = seat;
        this.price = price;
    }

    // save data in fiel
    public void insertInfo() {
        try {
            // ticketdata.txt save in Data
            file = new File("E:\\AIUB semister\\Java Project\\Data/ticketdata.txt");

            if (!file.exists()) {
                file.getParentFile().mkdirs(); //
                file.createNewFile(); // creat fiel
            }

            // append: true (Save previous data)
            fwriter = new FileWriter(file, true);

            // (,) for table
            // Sequence: Flight ID, Name, Date, Time, Source, Destination, Class,Seat, Price

            fwriter.write(flightId + "," + customerName + "," + date + "," +
                    departureTime + "," + arrivalTime + "," + source + "," +
                    destination + "," + flightClass + "," + seat + "," + price + "\n");

            fwriter.flush();
            fwriter.close();

        } catch (IOException ioe) {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error writing to file!");
        }
    }
}