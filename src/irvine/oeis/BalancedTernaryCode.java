package irvine.oeis;

import irvine.math.z.Z;

/**
 * Conversion between ordinary ternary numeral codes and balanced ternary values.
 * @author Gregory Morse
 */
public final class BalancedTernaryCode {

  private BalancedTernaryCode() {
  }

  /**
   * Read digits 0, 1, 2 as balanced digits 0, 1, -1.
   * @param code ordinary ternary numeral interpreted as a nonnegative integer
   * @return signed value of the balanced ternary digits
   */
  public static Z decode(Z code) {
    Z value = Z.ZERO;
    Z place = Z.ONE;
    while (!code.isZero()) {
      final Z[] qr = code.divideAndRemainder(Z.THREE);
      if (Z.ONE.equals(qr[1])) {
        value = value.add(place);
      } else if (Z.TWO.equals(qr[1])) {
        value = value.subtract(place);
      }
      code = qr[0];
      place = place.multiply(3);
    }
    return value;
  }

  /**
   * Write a signed integer in balanced ternary, then read the -1 digits as 2.
   * @param value signed integer
   * @return nonnegative encoded value
   */
  public static Z encode(final Z value) {
    final boolean negative = value.signum() < 0;
    Z remaining = value.abs();
    Z code = Z.ZERO;
    Z place = Z.ONE;
    while (!remaining.isZero()) {
      final long digit = remaining.mod(3);
      code = code.add(place.multiply(negative && digit != 0 ? 3 - digit : digit));
      remaining = remaining.subtract(digit == 2 ? -1 : digit).divide(3);
      place = place.multiply(3);
    }
    return code;
  }
}
