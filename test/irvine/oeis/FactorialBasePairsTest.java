package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a230.A230415;
import irvine.oeis.a231.A231713;
import irvine.oeis.a275.A275730;
import irvine.oeis.a301.A301872;
import irvine.oeis.a343.A343040;
import irvine.oeis.a343.A343042;
import irvine.oeis.a343.A343046;
import irvine.oeis.a354.A354438;
import irvine.oeis.transform.FactorialBaseDigits;
import junit.framework.TestCase;

/**
 * Tests the parsed digit operations and the two-dimensional table interfaces.
 * @author Gregory Morse
 */
public class FactorialBasePairsTest extends TestCase {

  public void testSquareCoordinates() {
    final A230415 hamming = new A230415();
    final A231713 distance = new A231713();
    assertEquals(Z.ONE, hamming.a(0, 4));
    assertEquals(Z.ONE, hamming.a(4, 0));
    assertEquals(Z.TWO, distance.a(0, 4));
    assertEquals(Z.TWO, distance.a(4, 0));
    assertEquals(Z.THREE, new A354438().a(13, 14));
    final A275730 clear = new A275730();
    assertEquals(Z.ONE, clear.a(13, 2));
    assertEquals(Z.valueOf(13), clear.a(13, Long.MAX_VALUE));
  }

  public void testLunarExamples() {
    assertEquals(Z.valueOf(15), new A343040().a(13, 14));
    final A343042 product = new A343042();
    assertEquals(Z.valueOf(272), product.a(13, 14));
    assertEquals(Z.valueOf(272), product.a(14, 13));
    assertEquals(Z.valueOf(5040), product.a(24, 24));
    assertEquals(Z.valueOf(840), new A343046().a(24, 24));
  }

  public void testLeastSquareWitness() {
    final A301872 sequence = new A301872();
    for (final long expected : new long[] {0, 1, 2, 9, 10, 25, 66, 188, 568, 1808}) {
      assertEquals(Z.valueOf(expected), sequence.next());
    }
  }

  public void testShiftInverseAndSignedExpansion() {
    for (long n = 0; n < 800; ++n) {
      final Z value = Z.valueOf(n);
      final Z shifted = FactorialBaseDigits.shiftLeft(value);
      assertEquals(value, FactorialBaseDigits.shiftRight(shifted, (d, p) -> d.equals(Z.valueOf(p)) ? d.subtract(1) : d));
    }
    assertEquals(Z.NEG_ONE, FactorialBaseDigits.alternating(Z.THREE, true));
    assertEquals(Z.valueOf(-4), FactorialBaseDigits.alternating(Z.FOUR, false));
  }
}
