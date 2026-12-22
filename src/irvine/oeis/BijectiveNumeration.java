package irvine.oeis;

import irvine.math.z.Z;

/**
 * Decimal concatenation of the digits in bijective numeration.
 * @author Gregory Morse
 */
public final class BijectiveNumeration {
  private BijectiveNumeration() {
  }

  /**
   * Encode a nonnegative integer using digits 1 through base.
   * @param n number to encode
   * @param base positive bijective base
   * @return concatenation of the decimal spellings of the digits, or zero for an empty word
   */
  public static Z encode(final Z n, final int base) {
    if (base == 1) {
      return Z.TEN.pow(n).subtract(1).divide(9);
    }
    if (n.isZero()) {
      return Z.ZERO;
    }
    final StringBuilder reverse = new StringBuilder();
    final Z radix = Z.valueOf(base);
    Z value = n;
    while (!value.isZero()) {
      final Z[] qr = value.subtract(1).divideAndRemainder(radix);
      for (int digit = qr[1].intValueExact() + 1; digit != 0; digit /= 10) {
        reverse.append((char) ('0' + digit % 10));
      }
      value = qr[0];
    }
    return new Z(reverse.reverse().toString());
  }
}
