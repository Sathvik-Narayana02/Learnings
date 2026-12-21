import java.io.IOException;
import java.sql.SQLException;

public class MultipleThrows {

    static void performOperation()
            throws IOException, SQLException {

        throw new IOException("File operation failed");
    }

    public static void main(String[] args) {

        try {
            performOperation();
        }
        catch (IOException | SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}