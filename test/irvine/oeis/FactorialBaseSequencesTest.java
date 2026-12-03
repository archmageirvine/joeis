package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a265.A265891;
import irvine.oeis.a265.A265894;
import irvine.oeis.a321.A321682;
import irvine.oeis.a376.A376702;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.FactorialBaseLeadingDigitSequence;
import junit.framework.TestCase;

/**
 * Tests the factorial thresholds and digit statistics.
 * @author Gregory Morse
 */
public class FactorialBaseSequencesTest extends TestCase {

  private static Z leadingDigit(final Z input) {
    Z n = input;
    long radix = 2;
    Z digit = Z.ZERO;
    while (!n.isZero()) {
      digit = Z.valueOf(n.mod(radix));
      n = n.divide(radix++);
    }
    return digit;
  }

  public void testMultiCharacterDigitsAndDecreasingInputs() {
    final long[] values = {0, 36287999, 36288000, 39916800, 2, 0, 24};
    final FactorialBaseLeadingDigitSequence sequence = new FactorialBaseLeadingDigitSequence(0,
      new LambdaSequence(0, n -> Z.valueOf(values[n.intValue()])));
    for (final long value : values) {
      assertEquals(leadingDigit(Z.valueOf(value)), sequence.next());
    }
  }

  public void testFactorialQuotients() {
    final A265891 odd = new A265891();
    final A265894 even = new A265894();
    for (int n = 0; n < 128; ++n) {
      final Z e = Functions.FACTORIAL.z(2L * n).divide(Functions.FACTORIAL.z(n));
      assertEquals(leadingDigit(e), even.next());
      assertEquals(leadingDigit(e.multiply(2L * n + 1)), odd.next());
    }
  }

  public void testTrailingZerosAndShift() {
    assertEquals(Z.THREE, FactorialBaseDigits.significantLength(Z.valueOf(132)));
    assertEquals(Z.ZERO, FactorialBaseDigits.significantLength(Z.ZERO));
    assertEquals(Z.EIGHT, FactorialBaseDigits.shiftLeft(Z.THREE));
    assertEquals(Z.valueOf(5), FactorialBaseDigits.complement(Z.THREE));
  }

  public void testRestrictedEnumeration() {
    final A321682 distinct = new A321682();
    final A376702 decreasing = new A376702();
    for (long n = 0; n < 800; ++n) {
      final Z value = Z.valueOf(n);
      final List<Z> digits = ZUtils.factorialBaseList(value);
      if (new HashSet<>(digits).size() == digits.size()) {
        assertEquals(value, distinct.next());
      }
      if (n > 0) {
        final List<Z> nonzero = new ArrayList<>(digits);
        nonzero.removeIf(Z::isZero);
        boolean correct = true;
        for (int k = 1; k < nonzero.size(); ++k) {
          correct &= nonzero.get(k - 1).compareTo(nonzero.get(k)) > 0;
        }
        if (correct) {
          assertEquals(value, decreasing.next());
        }
      }
    }
  }
}
