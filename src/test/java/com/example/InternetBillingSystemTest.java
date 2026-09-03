import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.Test;

public class InternetBillingSystemTest {
    @Test
    public void testMonthlyBillsForAllPlans() {
        String input = "3\n"
                + "Alice\nB001\nBasic\n40\n"
                + "Bob\nS001\nStandard\n175\n"
                + "Carol\nP001\nPremium\n325\n";
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output));
            InternetBillingSystem.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        String billOutput = output.toString(StandardCharsets.UTF_8);
        assertTrue(billOutput.contains("TOTAL    : $19.99"));
        assertTrue(billOutput.contains("TOTAL    : $64.99"));
        assertTrue(billOutput.contains("TOTAL    : $82.49"));
        assertTrue(billOutput.contains("Extra GB : 25.00 GB"));
        assertTrue(billOutput.contains("Total expected revenue: $167.47"));
    }
}
