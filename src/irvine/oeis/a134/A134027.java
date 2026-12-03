package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A134027 Nonnegative numbers that are palindromes in balanced ternary representation.
 * @author Gregory Morse
 */
public class A134027 extends CachedSequence {

  /** Construct the sequence. */
  public A134027() {
    super(1, A134027::palindrome);
  }

  private static Z palindrome(final Z index) {
    if (Z.ONE.equals(index)) {
      return Z.ZERO;
    }
    Z n = index.subtract(2);
    Z count = Z.ONE;
    int length = 1;
    // At fixed length the first trit is 1 and the other first-half trits are free.
    while (n.compareTo(count) >= 0) {
      n = n.subtract(count);
      if ((++length & 1) != 0) {
        count = count.multiply(3);
      }
    }
    final int[] digits = new int[length];
    digits[0] = 1;
    digits[length - 1] = 1;
    for (int k = (length - 1) / 2; k > 0; --k) {
      final Z[] qr = n.divideAndRemainder(Z.THREE);
      digits[k] = qr[1].intValue() - 1;
      digits[length - 1 - k] = digits[k];
      n = qr[0];
    }
    Z value = Z.ZERO;
    for (final int digit : digits) {
      value = value.multiply(3).add(digit);
    }
    return value;
  }
}
