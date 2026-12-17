package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a201.A201209;
import irvine.oeis.a201.A201216;
import junit.framework.TestCase;

/**
 * Tests the corresponding classes.
 * @author Gregory Morse
 */
public class RunningAverageSelectorTest extends TestCase {

  public void testSquares() {
    final Sequence square = new A201209();
    final Sequence table = new A201216();
    for (int diagonal = 2; diagonal <= 8; ++diagonal) {
      for (int row = 1; row < diagonal; ++row) {
        final Z term = table.next();
        if (row * 2 == diagonal) {
          assertEquals(square.next(), term);
        }
      }
    }
  }
}
