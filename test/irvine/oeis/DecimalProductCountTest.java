package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a346.A346952;
import junit.framework.TestCase;

/**
 * Check the digit-count sieve against explicit products.
 * @author Gregory Morse
 */
public class DecimalProductCountTest extends TestCase {

  public void testByProducts() {
    final A346952 seq = new A346952();
    for (int limit = 10; limit <= 100000; limit *= 10) {
      final boolean[] seen = new boolean[limit];
      for (int a = 3; a * a < limit; a += 10) {
        for (int b = a; a * b < limit; b += 10) {
          seen[a * b] = true;
        }
      }
      long count = 0;
      for (int n = limit / 10; n < limit; ++n) {
        if (seen[n]) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
