package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Last digits of successive rows cut from the concatenation of positive integers.
 * @author Gregory Morse
 */
public final class NaturalNumberDigitDiagonal {

  private NaturalNumberDigitDiagonal() {
  }

  /**
   * Return the last digit of row n, where row n has length n.
   * @param n row number (starting at 1)
   * @param base radix
   * @return the digit
   */
  public static Z digit(final long n, final int base) {
    if (n < 1 || base < 2) {
      throw new IllegalArgumentException();
    }
    Z index = Functions.TRIANGULAR.z(n).subtract(1);
    Z first = Z.ONE;
    for (int width = 1; ; ++width) {
      final Z block = first.multiply(base - 1L).multiply(width);
      if (index.compareTo(block) < 0) {
        final Z[] term = index.divideAndRemainder(Z.valueOf(width));
        return first.add(term[0]).divide(Z.valueOf(base).pow(width - 1 - term[1].intValue())).mod(Z.valueOf(base));
      }
      index = index.subtract(block);
      first = first.multiply(base);
    }
  }

  /**
   * Return the first row whose last digit is the prescribed value.
   * @param base radix
   * @param digit desired digit
   * @return first row index
   */
  public static Z firstPosition(final int base, final int digit) {
    if (base < 2 || digit < 0 || digit >= base) {
      throw new IllegalArgumentException();
    }
    final Z wanted = Z.valueOf(digit);
    long n = 1;
    while (!wanted.equals(digit(n, base))) {
      n = Math.incrementExact(n);
    }
    return Z.valueOf(n);
  }
}
