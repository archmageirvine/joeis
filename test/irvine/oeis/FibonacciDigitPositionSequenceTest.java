package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent arithmetic check of the first-digit-position search.
 * @author Gregory Morse
 */
public class FibonacciDigitPositionSequenceTest extends TestCase {

  public void testPositions() {
    for (int d = 0; d < 10; ++d) {
      final Sequence indices = new FibonacciDigitPositionSequence(d, false);
      final Sequence values = new FibonacciDigitPositionSequence(d, true);
      for (int n = 0; n < 20; ++n) {
        Z f = Z.ZERO;
        Z g = Z.ONE;
        int i = 0;
        final Z place = Z.TEN.pow(n);
        while (!(n == 0 && d == 0 && i == 0) && (f.compareTo(place) < 0 || f.divide(place).mod(10) != d)) {
          final Z next = f.add(g);
          f = g;
          g = next;
          ++i;
        }
        assertEquals(Z.valueOf(i), indices.next());
        assertEquals(f, values.next());
      }
    }
  }
}
