package irvine.oeis.base;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check finite-state enumeration against polynomial division and multiplication.
 * @author Gregory Morse
 */
public class CarrylessMultiplierSequenceTest extends TestCase {

  public void testAnyMultiplier() {
    for (final int c : new int[] {3, 5, 11, 25, 49}) {
      for (final boolean odd : new boolean[] {false, true}) {
        final CarrylessMultiplierSequence seq = new CarrylessMultiplierSequence(c, 0, odd);
        for (long k = odd ? 1 : 0; k < 4096; k += odd ? 2 : 1) {
          final Z n = Z.valueOf(k);
          if (k == 0 || BinaryPolynomial.divideAndRemainder(n.multiply(c), n)[1].isZero()) {
            assertEquals("c=" + c, n, seq.next());
          }
        }
        assertTrue(seq.next().compareTo(Z.valueOf(4096)) >= 0);
      }
    }
  }

  public void testFixedMultiplier() {
    final CarrylessMultiplierSequence seq = new CarrylessMultiplierSequence(25, 41, false);
    for (long k = 0; k < 4096; ++k) {
      final Z n = Z.valueOf(k);
      if (BinaryPolynomial.multiply(Z.valueOf(41), n).equals(n.multiply(25))) {
        assertEquals(n, seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(4096)) >= 0);
  }
}
