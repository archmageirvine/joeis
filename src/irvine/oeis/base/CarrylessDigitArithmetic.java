package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a059.A059692;

/**
 * Digitwise addition and polynomial arithmetic without carries.
 * @author Gregory Morse
 */
public final class CarrylessDigitArithmetic {

  private static final class Arithmetic extends A059692 {
    private Z add(final int base, final Z a, final Z b) {
      return nimSum(base, a, b);
    }

    private Z product(final int base, final Z a, final long b) {
      return nimProduct(base, a, b);
    }
  }

  private static final Arithmetic ARITHMETIC = new Arithmetic();

  private CarrylessDigitArithmetic() {
  }

  /**
   * Add without carries.
   * @param base digit base
   * @param a first operand
   * @param b second operand
   * @return digitwise sum
   */
  public static Z add(final int base, Z a, Z b) {
    if (base <= 10) {
      return ARITHMETIC.add(base, a, b);
    }
    Z result = Z.ZERO;
    Z place = Z.ONE;
    while (!a.isZero() || !b.isZero()) {
      result = result.add(place.multiply((a.mod(base) + b.mod(base)) % base));
      place = place.multiply(base);
      a = a.divide(base);
      b = b.divide(base);
    }
    return result;
  }

  /**
   * Multiply without carries.
   * @param base digit base, between 2 and 10
   * @param a first operand
   * @param b second operand
   * @return carryless product
   */
  public static Z multiply(final int base, final Z a, final long b) {
    return ARITHMETIC.product(base, a, b);
  }

  private static int[] digits(final int base, final Z n) {
    final String s = n.toString(base);
    final int[] digits = new int[s.length()];
    for (int k = 0; k < digits.length; ++k) {
      digits[k] = s.charAt(digits.length - 1 - k) - '0';
    }
    return digits;
  }

  private static int[] product(final int[] a, final int[] b) {
    final int[] c = new int[a.length + b.length - 1];
    for (int i = 0; i < a.length; ++i) {
      if (a[i] != 0) {
        for (int j = 0; j < b.length; ++j) {
          c[i + j] = (c[i + j] + a[i] * b[j]) % 10;
        }
      }
    }
    int len = c.length;
    while (len > 1 && c[len - 1] == 0) {
      --len;
    }
    return len == c.length ? c : Arrays.copyOf(c, len);
  }

  /**
   * Raise a decimal digit polynomial to a power modulo 10.
   * @param n encoded polynomial
   * @param exponent nonnegative exponent
   * @return encoded power
   */
  public static Z decimalPower(final Z n, long exponent) {
    int[] a = digits(10, n);
    int[] prod = {1};
    while (exponent != 0) {
      if ((exponent & 1) != 0) {
        prod = product(prod, a);
      }
      exponent >>>= 1;
      if (exponent != 0) {
        a = product(a, a);
      }
    }
    final StringBuilder sb = new StringBuilder(prod.length);
    for (int k = prod.length - 1; k >= 0; --k) {
      sb.append(prod[k]);
    }
    return new Z(sb);
  }

  /**
   * Test exact division with ternary digits interpreted as coefficients over GF(3).
   * @param a dividend
   * @param b nonzero divisor
   * @return whether the ternary polynomial division is exact
   */
  public static boolean dividesTernary(final Z a, final Z b) {
    final int[] rem = digits(3, a);
    final int[] divisor = digits(3, b);
    final int degree = divisor.length - 1;
    final int inverse = divisor[degree]; // 1 and 2 are their own inverses modulo 3.
    for (int k = rem.length - 1; k >= degree; --k) {
      final int c = (rem[k] * inverse) % 3;
      for (int j = 0; j <= degree; ++j) {
        final int index = k - degree + j;
        rem[index] = Math.floorMod(rem[index] - c * divisor[j], 3);
      }
    }
    for (final int r : rem) {
      if (r != 0) {
        return false;
      }
    }
    return true;
  }
}
