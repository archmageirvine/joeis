package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243620 Prime numbers whose digital sum equals the number of bits in its binary expansion. No zeros allowed in the decimal expansion.
 * @author Gregory Morse
 */
public class A243620 extends FilterSequence {

  private static boolean accept(final Z prime) {
    int remaining = prime.bitLength();
    final String digits = prime.toString();
    for (int k = 0; k < digits.length(); ++k) {
      final int digit = digits.charAt(k) - '0';
      if (digit == 0 || (remaining -= digit) < 0) {
        return false;
      }
    }
    return remaining == 0;
  }

  /** Construct the sequence. */
  public A243620() {
    super(1, new A000040(), A243620::accept);
  }
}
