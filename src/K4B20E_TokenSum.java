import javax.swing.JOptionPane;
import java.util.*;

public class K4B20E_TokenSum {

    public static void main(String[] args) {

        int sum = 0;

        String numbers = JOptionPane.showInputDialog(
                "input numbers,\n(separated by spaces): "
        );

        StringTokenizer tokens = new StringTokenizer(numbers);

        while (tokens.hasMoreTokens()) {
            sum = sum + Integer.parseInt(tokens.nextToken());
        }

        JOptionPane.showMessageDialog(null, "Sum: " + sum);
    }
}

// can be also done using scanner