package irvine.oeis.prime;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class FinitePrimeClosureTest extends TestCase {

  public void testClosure() {
    final FinitePrimeClosure seq = new FinitePrimeClosure((x, y) -> x * y + 1, 4, 2, 2);
    for (final long n : new long[] {2, 4, 5, 11, 17, 23, 47}) {
      assertEquals(Z.valueOf(n), seq.next());
    }
    assertNull(seq.next());
  }
}
