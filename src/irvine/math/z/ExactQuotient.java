package irvine.math.z;

/**
 * Integer quotients that must not be rounded.
 * @author Gregory Morse
 */
public final class ExactQuotient {

  private ExactQuotient() {
  }

  /**
   * Divide two integers with no remainder.
   * @param numerator dividend
   * @param denominator divisor
   * @return the integer quotient
   * @throws ArithmeticException if the divisor is zero or the quotient is not an integer
   */
  public static Z divide(final Z numerator, final Z denominator) {
    final Z[] qr = numerator.divideAndRemainder(denominator);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral quotient");
    }
    return qr[0];
  }

  /**
   * Divide an integer by a machine integer with no remainder.
   * @param numerator dividend
   * @param denominator divisor
   * @return the integer quotient
   */
  public static Z divide(final Z numerator, final long denominator) {
    return divide(numerator, Z.valueOf(denominator));
  }
}
