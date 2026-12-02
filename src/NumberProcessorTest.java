import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberProcessorTest {

    private final NumberProcessor processor = new NumberProcessor();

    // --- Giải quyết Issue #1: Statement Coverage ---
    @Test
    void testSumPositiveEvens_NullArray() {
        assertEquals(0, processor.sumPositiveEvens(null));
    }

    @Test
    void testSumPositiveEvens_WithPositiveEven() {
        int[] input = {2, 4};
        assertEquals(6, processor.sumPositiveEvens(input));
    }
