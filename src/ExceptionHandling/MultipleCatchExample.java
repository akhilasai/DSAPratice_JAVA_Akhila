package ExceptionHandling;

import java.sql.SQLException;

public class MultipleCatchExample {

        public static void main(String[] args) {
            try {
                // Simulate a SQL exception
                throw new SQLException("Database error occurred");

                // Uncomment below to simulate arithmetic overflow (divide by zero)
                // int result = 10 / 0;
            }catch (Exception e) {
                System.out.println("Caught General Exception: " + e.getMessage());
            }
//            catch (SQLException e) {
//                System.out.println("Caught SQLException: " + e.getMessage());
//            } catch (ArithmeticException e) {
//                System.out.println("Caught ArithmeticException (overflow): " + e.getMessage());
//            }
        }


}
