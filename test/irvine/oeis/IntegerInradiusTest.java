package irvine.oeis;

import irvine.math.function.Functions;
import irvine.oeis.a120.A120062;
import irvine.oeis.a120.A120063;
import irvine.oeis.a120.A120064;
import irvine.oeis.a120.A120252;
import irvine.oeis.a120.A120261;
import irvine.oeis.a120.A120570;
import irvine.oeis.a120.A120572;
import junit.framework.TestCase;

/**
 * Tests the corresponding class by direct enumeration.
 * @author Gregory Morse
 */
public class IntegerInradiusTest extends TestCase {

  public void testSmall() {
    final Sequence[] seq = {new A120062(), new A120063(), new A120064(), new A120252(), new A120261(), new A120570(), new A120572()};
    for (long n = 1; n <= 50; ++n) {
      final long[] expected = {0, Long.MAX_VALUE, Long.MAX_VALUE, 0, 0, Long.MAX_VALUE, Long.MAX_VALUE};
      final long h = n * n;
      for (long x = 1; x * x <= 3 * h; ++x) {
        for (long y = x; x * y <= 3 * h; ++y) {
          final long num = h * (x + y);
          final long den = x * y - h;
          if (den > 0 && num % den == 0 && num / den >= y) {
            final long z = num / den;
            final long g = Functions.GCD.l(x + y, Functions.GCD.l(x + z, y + z));
            ++expected[0];
            expected[1] = Math.min(expected[1], y + z);
            expected[2] = Math.min(expected[2], x + z);
            expected[3] += Functions.GCD.l(g, n) == 1 ? 1 : 0;
            expected[4] += g == 1 ? 1 : 0;
            expected[5] = Math.min(expected[5], 2 * (x + y + z));
            expected[6] = Math.min(expected[6], n * (x + y + z));
          }
        }
      }
      for (int j = 0; j < seq.length; ++j) {
        assertEquals(expected[j], seq[j].next().longValueExact());
      }
    }
  }
}
