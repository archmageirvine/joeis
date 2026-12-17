package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ImplicitPowerSeriesTest extends TestCase {

  public void testCatalan() {
    final Sequence seq = new ImplicitPowerSeries() {
      @Override
      protected Z solve(final int n) {
        // A = 1 + x A^2, so 1/A = 1 - x A.
        final Z value = power(n - 1, 2);
        assertEquals(value, power(n, -1).add(power(n - 1, 1)));
        return value;
      }
    };
    for (int n = 0; n <= 24; ++n) {
      assertEquals(Functions.CATALAN.z(n), seq.next());
    }
  }

  public void testSubstitution() {
    final Sequence seq = new ImplicitPowerSubstitution(n -> 0);
    for (int n = 0; n <= 15; ++n) {
      assertEquals(n <= 1 ? Z.ONE : Z.ZERO, seq.next());
    }
  }
}
