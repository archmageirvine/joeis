package irvine.oeis.a391;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the digit search with filtering the underlying semiprimes.
 * @author Gregory Morse
 */
public class A391331Test extends TestCase {

  public void testAgainstSemiprimeFilter() {
    final A391331 fast = new A391331();
    final A391332 filter = new A391332();
    for (int k = 0; k < 100; ++k) {
      Z n;
      do {
        n = filter.next();
      } while (n.mod(3) == 0);
      assertEquals(n, fast.next());
    }
  }
}
