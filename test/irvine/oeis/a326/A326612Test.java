package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.a001.A001175;
import junit.framework.TestCase;

/**
 * Check the factor sieve against direct Pisano periods across its first block boundary.
 * @author Gregory Morse
 */
public class A326612Test extends TestCase {

  public void testDirectRecords() {
    final A326612 seq = new A326612();
    long old = 0;
    for (int n = 1; n <= 17000; ++n) {
      final long p = A001175.pisanoPeriod(n);
      if (p > old) {
        assertEquals(Z.valueOf(n), seq.next());
        old = p;
      }
    }
  }
}
