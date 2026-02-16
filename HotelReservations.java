import java.sql.*;
import java.util.Scanner;

public class HotelReservations {
    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String user = "root";
    private static final String password = "Navneet@2011";
    public static void main(String[] args) throws SQLException, ClassNotFoundException,InterruptedException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            Connection con = DriverManager.getConnection(url,user,password);
            try (Statement st = con.createStatement()) {
                while (true) {
                    System.out.println();
                    System.out.println("HOTEL MANAGEMENT SYSTEM");
                    Scanner sc = new Scanner(System.in);
                    System.out.println("1. Reserve a Room");
                    System.out.println("2. View Reservations");
                    System.out.println("3. Get Room Number");
                    System.out.println("4. Update Reservation Details");
                    System.out.println("5. Delete Reservation");
                    System.out.println("0. Exit");
                    System.out.print("Enter your choice: ");
                    int choice = sc.nextInt();
                    sc.nextLine();
                    switch (choice) {
                        case 1:
                            reserveRoom(sc, st);
                            break;
                        case 2:
                            viewReservations(st);
                            break;
                        case 3:
                            getRoom(sc,st);
                            break;
                        case 4:
                            updateReservations(sc,st);
                            break;
                        case 5:
                            deleteReservations(sc,st);
                            break;
                        case 0:
                            exit();
                            sc.close();
                            return;
                        default:
                            System.out.println("Wrong choice");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    private static void reserveRoom(Scanner sc, Statement st) {
        try{
            System.out.print("Enter Guest Name: ");
            String guest_name = sc.nextLine();
            System.out.print("Enter the room number: ");
            int room_no = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Contact number: ");
            String contact_number = sc.next();
            String sql = "INSERT INTO reservations (guest_name, room_number, contact_number) " +
                    "VALUES('"+guest_name+"', "+room_no+", '"+contact_number+"')";

            int affectedRows = st.executeUpdate(sql);
            if(affectedRows > 0){
                System.out.println("Reservation has been reserved!");
            }
            else{
                System.out.println("Reservation failed!!!");
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    private static void viewReservations(Statement st) {
        String  sql = "SELECT * FROM reservations";
        try {
            ResultSet rs = st.executeQuery(sql);
            System.out.println("=======================================================================================");
            System.out.println("Reservation Table:- ");
            while(rs.next()){
                int reservation_id = rs.getInt("reservation_id");
                String guest_name = rs.getString("guest_name");
                String room_number = rs.getString("room_number");
                String contact_number = rs.getString("contact_number");
                System.out.println(reservation_id+" "+guest_name+" "+room_number+" "+contact_number);
            }
            System.out.println("=======================================================================================");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static void getRoom(Scanner sc, Statement st) {
        System.out.print("Enter Guest Reservation id: ");
        int reservation_id = sc.nextInt();
        System.out.print("Enter Guest Name: ");
        String guest_name = sc.next();
        String sql = "SELECT room_number FROM reservations"+
                " WHERE reservation_id = "+ reservation_id +
                " AND guest_name = '"+guest_name+"'";
        try {
            ResultSet rs = st.executeQuery(sql);
            if(rs.next()){
                String room_number = rs.getString("room_number");
                System.out.println(reservation_id+" "+guest_name+" "+room_number);
            }
            else{
                System.out.println("Reservation not found for given id/name!");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static void updateReservations(Scanner sc, Statement st) {
        System.out.print("Enter Guest Reservation id which is to be updated: ");
        int reservation_id = sc.nextInt();

        if(!(reservationExists(st,reservation_id))){
            System.out.println("Reservation not found for given id!");
            return;
        }

        System.out.print("Enter Guest Name: ");
        String guest_name = sc.next();
        System.out.print("Enter Room number: ");
        String room_number = sc.next();
        System.out.print("Enter Contact number: ");
        String contact_number = sc.next();

        String sql = "UPDATE reservations SET guest_name = '"+ guest_name +"', "+
                "room_number = " + room_number + ", "+
                "contact_number = '" + contact_number + "' "+
                "WHERE reservation_id = " + reservation_id;
        try {
            int affectedRows = st.executeUpdate(sql);
            if(affectedRows > 0){
                System.out.println("Reservation has been updated!");
            }
            else{
                System.out.println("Reservation Updating failed!!!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void deleteReservations(Scanner sc, Statement st) {
        System.out.print("Enter Guest Reservation id which is to be deleted: ");
        int reservation_id = sc.nextInt();

        if(!(reservationExists(st, reservation_id))){
            System.out.println("Reservation not found for given id!");
            return;
        }

        String sql = "DELETE FROM reservations WHERE reservation_id = " + reservation_id;
        try {
            int affectedRows = st.executeUpdate(sql);
            if(affectedRows > 0){
                System.out.println("Reservation has been deleted!");
            }
            else{
                System.out.println("Reservation deleting failed!!!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static boolean reservationExists(Statement st, int reservationId) {
        String sql = "SELECT * FROM reservations WHERE reservation_id = " + reservationId;

        try {
            ResultSet rs = st.executeQuery(sql);
            return (rs.next());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private static void exit()  {
        System.out.print("Exiting Hotel Management System");
        int i = 5;
        while(i-- > 0){
            System.out.print(".");
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                e.getMessage();
            }
        }
        System.out.println();
        System.out.println("Thank you for using Hotel Management System!");
    }
}
