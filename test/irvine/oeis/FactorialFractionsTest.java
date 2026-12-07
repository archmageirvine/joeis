package irvine.oeis;

import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.FactorialFractions;
import irvine.math.z.Z;
import irvine.oeis.a294.A294168;
import irvine.oeis.a343.A343506;
import junit.framework.TestCase;

/**
 * Independent checks for factorial-base fractions and denominator enumeration.
 * @author Gregory Morse
 */
public class FactorialFractionsTest extends TestCase {

  public void testUnitFractionAndTriangle() {
    assertEquals(List.of(Z.ZERO, Z.ONE, Z.TWO), FactorialFractions.reciprocalDigits(Z.FOUR));
    final A294168 sequence = new A294168();
    for (final long d : new long[] {0, 1, 0, 2, 0, 1, 2}) {
      assertEquals(Z.valueOf(d), sequence.next());
    }
  }

  public void testReflection() {
    assertEquals(new Q(7, 12), FactorialFractions.mirrorInteger(Z.valueOf(13)));
    for (long n = 2; n <= 200; ++n) {
      final Z mirror = FactorialFractions.mirrorReciprocal(Z.valueOf(n));
      assertEquals(new Q(1, n), FactorialFractions.mirrorInteger(mirror));
    }
  }

  private static boolean binary(final long n) {
    long remain = 1 % n;
    for (long radix = 2; remain != 0; ++radix) {
      remain *= radix;
      if (remain / n > 1) {
        return false;
      }
      remain %= n;
    }
    return true;
  }

  public void testPrefixEnumerationIsOrderedAndExhaustive() {
    final A343506 sequence = new A343506();
    for (long n = 1; n <= 5500; ++n) {
      if (binary(n)) {
        assertEquals(Z.valueOf(n), sequence.next());
      }
    }
  }
}
