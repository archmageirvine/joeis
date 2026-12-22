package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333776 Scan the binary representation of n from right to left; at each 1, reverse the bits to the right and excluding this 1. The resulting binary representation is that of a(n).
 * @author Gregory Morse
 */
public class A333776 extends LambdaSequence {

  /** Construct the sequence. */
  public A333776() {
    super(0, A333776::reverseSuffixes);
  }

  private static Z reverseSuffixes(final long n) {
    final String bits = Long.toBinaryString(n);
    final StringBuilder suffix = new StringBuilder(bits.length());
    for (int k = bits.length() - 1; k >= 0; --k) {
      final char bit = bits.charAt(k);
      if (bit == '1') {
        suffix.reverse();
      }
      suffix.insert(0, bit);
    }
    return new Z(suffix.toString(), 2);
  }
}
