package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import junit.framework.TestCase;

/**
 * Check numeric order and transitions beyond the old signed-long boundary.
 * @author Gregory Morse
 */
public class FibonacciWordSuccessorTest extends TestCase {

  public void testLiteralScan() {
    final A003714 ordinary = new A003714();
    final A003754 dual = new A003754();
    for (int n = 0; n < 18000; ++n) {
      final String bits = Integer.toBinaryString(n);
      if (!bits.contains("11")) {
        assertEquals(Z.valueOf(n), ordinary.next());
      }
      if (!bits.contains("00")) {
        assertEquals(Z.valueOf(n), dual.next());
      }
    }
  }

  public void testSignedLongBoundary() {
    assertEquals(Z.ONE.shiftLeft(63), A003714.successor(new Z("10".repeat(31) + "1", 2)));
    assertEquals(new Z("11" + "01".repeat(30) + "0", 2),
      A003754.successor(Z.ONE.shiftLeft(61).multiply(3).subtract(1)));
    assertEquals(new Z("10".repeat(32), 2), A003754.successor(Z.valueOf(Long.MAX_VALUE)));
  }

  public void testWideRanks() {
    for (int k = 1; k < 260; k += 7) {
      final Z rank = Z.ONE.shiftLeft(k).add(3L * k);
      assertEquals(Zeckendorf.encode(rank.add(1)), A003714.successor(Zeckendorf.encode(rank)));
      assertEquals(Zeckendorf.dual(rank.add(1)), A003754.successor(Zeckendorf.dual(rank)));
    }
  }
}
