package irvine.oeis.base;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests exact highly-composite records and divisor searches by brute force at small inputs.
 * @author Gregory Morse
 */
public class HighlyCompositeDivisorSequenceTest extends TestCase {

  public void testRecords() {
    final HighlyCompositeNumbers sequence = new HighlyCompositeNumbers();
    final int[] tau = new int[4097];
    for (int d = 1; d < tau.length; ++d) {
      for (int m = d; m < tau.length; m += d) {
        ++tau[m];
      }
    }
    int record = 0;
    for (int m = 1; m < tau.length; ++m) {
      if (tau[m] > record) {
        assertEquals(Z.valueOf(m), sequence.next());
        record = tau[m];
      }
    }
    assertTrue(sequence.next().compareTo(Z.valueOf(tau.length - 1)) > 0);
  }

  public void testNearestDivisors() {
    for (int n = 1; n <= 1200; ++n) {
      int lower = 1;
      for (int d = 2; d * d <= n; ++d) {
        if (n % d == 0) {
          lower = d;
        }
      }
      assertEquals(Z.valueOf(lower), HighlyCompositeDivisorSequence.nearRoot(Z.valueOf(n)));
    }
  }
}
