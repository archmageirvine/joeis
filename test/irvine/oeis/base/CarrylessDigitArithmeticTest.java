package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.a169.A169890;
import irvine.oeis.a169.A169891;
import irvine.oeis.a169.A169892;
import irvine.oeis.a169.A169898;
import irvine.oeis.a169.A169918;
import junit.framework.TestCase;

/**
 * Compare the digit algorithms with explicit multiplication and factor pairs.
 * @author Gregory Morse
 */
public class CarrylessDigitArithmeticTest extends TestCase {

  public void testPowerAgainstRepeatedProducts() {
    for (long n = 0; n < 60; ++n) {
      Z pow = Z.ONE;
      for (int k = 0; k <= 10; ++k) {
        assertEquals(pow, CarrylessDigitArithmetic.decimalPower(Z.valueOf(n), k));
        pow = CarrylessDigitArithmetic.multiply(10, pow, n);
      }
    }
  }

  public void testTernaryDivisionAgainstProducts() {
    for (long d = 1; d < 12; ++d) {
      final boolean[] has = new boolean[81];
      final Z divisor = Z.valueOf(d);
      for (long q = 0; q < has.length; ++q) {
        final Z product = CarrylessDigitArithmetic.multiply(3, divisor, q);
        if (product.compareTo(Z.valueOf(has.length)) < 0) {
          has[product.intValueExact()] = true;
        }
      }
      for (int n = 0; n < has.length; ++n) {
        assertEquals(has[n], CarrylessDigitArithmetic.dividesTernary(Z.valueOf(n), divisor));
      }
    }
  }

  public void testDigitRulesAndMultiplicity() {
    assertEquals(Z.valueOf(294), new A169918().a(12));
    assertEquals(Z.valueOf(15), CarrylessDigitArithmetic.add(12, Z.valueOf(11), Z.valueOf(16)));
    final A169890 sum = new A169890();
    assertEquals(Z.ZERO, sum.next());
    assertEquals(Z.ONE, sum.next());
    assertEquals(Z.THREE, sum.next());
    assertEquals(Z.FIVE, new A169891().a(5));
    assertEquals(Z.valueOf(19), new A169892().a(5));
    assertEquals(Z.NINE, new A169898().a(5));
  }
}
