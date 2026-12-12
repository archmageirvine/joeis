package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.a089.A089247;
import irvine.oeis.a105.A105119;
import irvine.oeis.a115.A115627;
import irvine.oeis.a153.A153212;
import irvine.oeis.a225.A225891;
import irvine.oeis.a242.A242415;
import irvine.oeis.a242.A242419;
import irvine.oeis.a260.A260737;
import irvine.oeis.a261.A261079;
import irvine.oeis.a300.A300820;
import irvine.oeis.a320.A320389;
import irvine.oeis.a320.A320390;
import irvine.oeis.a376.A376886;
import irvine.oeis.a376.A376888;
import irvine.oeis.a378.A378886;
import junit.framework.TestCase;

/**
 * Check reordered prime signatures and factorial multiplicities.
 * @author Gregory Morse
 */
public class PrimeSignatureTransformsTest extends TestCase {

  public void testRotationAndReversal() {
    final A105119 right = new A105119();
    final A225891 left = new A225891();
    final A153212 swap = new A153212();
    final A242415 reverseGaps = new A242415();
    final A242419 reverseBoth = new A242419();
    for (long n = 1; n <= 50; ++n) {
      final Z expected = Z.valueOf(n);
      assertEquals(expected, left.a(right.a(n)));
      assertEquals(expected, swap.a(swap.a(n)));
      assertEquals(expected, reverseGaps.a(reverseGaps.a(n)));
      assertEquals(expected, reverseBoth.a(reverseBoth.a(n)));
    }
    assertEquals(Z.valueOf(90), right.a(60));
    assertEquals(Z.valueOf(150), left.a(60));
  }

  public void testDifferentOrderings() {
    assertEquals(Z.valueOf(45), new A089247().a(75));
    assertEquals(Z.valueOf(18), new A320389().a(75));
    assertEquals(Z.valueOf(32), new A320390().a(72));
    assertEquals(Z.TWO, new A300820().a(70));
    assertEquals(Z.ONE, new A378886().a(70));
    assertEquals(Z.valueOf(6), new A260737().a(20));
    assertEquals(Z.FOUR, new A261079().a(20));
  }

  public void testFactorialDigits() {
    assertEquals(8, A115627.valuation(10, 2));
    assertEquals(1, A115627.valuation(11, 7));
    assertEquals(Z.ONE, new A376886().a(16));
    assertEquals(Z.valueOf(21), new A376888().a(16));
  }
}
