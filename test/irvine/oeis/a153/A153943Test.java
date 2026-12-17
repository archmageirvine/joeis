package irvine.oeis.a153;

import irvine.oeis.TriangularSubtriangleLimit;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A153943Test extends TestCase {

  public void testBoundary() {
    final A153943 seq = new A153943();
    for (int k = 0; k < 5; ++k) {
      seq.next();
    }
    assertEquals(8, seq.next().intValueExact());
  }

  public void testSmall() {
    // At side 4 the corner, edge and center orbits have sizes 3, 6 and 1.
    for (int limit = 1; limit <= 10; ++limit) {
      final TriangularSubtriangleLimit seq = new TriangularSubtriangleLimit(4, limit, false, TriangularSubtriangleLimit.Symmetry.BOTH);
      for (int k = 0; k < 4; ++k) {
        seq.next();
      }
      int count = 0;
      for (int mask = 0; mask < 8; ++mask) {
        if (3 * (mask & 1) + 6 * ((mask >> 1) & 1) + (mask >> 2) <= limit) {
          ++count;
        }
      }
      assertEquals(count, seq.next().intValueExact());
    }
  }
}
