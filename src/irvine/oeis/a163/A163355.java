package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A163355 Permutation of integers for constructing Hilbert curve in N x N grid.
 * @author Gregory Morse
 */
public class A163355 extends Sequence0 implements DirectSequence {

  private static final int[][] DIGITS = {{0, 1, 3, 2}, {0, 3, 1, 2}};
  private static final int[][] SUFFIX = {{0, 1, 2, 1}, {0, 2, 1, 1}};
  private long mN = -1;

  /**
   * Apply the Hilbert input-digit transformation.
   */
  public static int inputDigit(final int state, final int digit) {
    final int d = (state & 2) == 0 ? digit : digit ^ 3;
    return (state & 1) == 0 ? d : ((d & 1) << 1) | (d >>> 1);
  }

  /**
   * Apply the Hilbert output-digit transformation.
   */
  public static int outputDigit(final int parity, final int digit) {
    return DIGITS[parity][digit];
  }

  /**
   * Return the Hilbert transformation of the suffix state.
   */
  public static int suffixTransform(final int parity, final int digit) {
    return SUFFIX[parity][digit];
  }

  // Read high to low, carrying the two commuting suffix involutions:
  // swap the two bits of each digit, and complement both bits.
  /**
   * Apply the Hilbert permutation to a nonnegative index.
   */
  public static long hilbertIndex(final long n) {
    long res = 0;
    int state = 0;
    final int highest = (63 - Long.numberOfLeadingZeros(n)) & ~1;
    for (int shift = highest; shift >= 0; shift -= 2) {
      final int parity = (shift >>> 1) & 1;
      final int digit = inputDigit(state, (int) (n >>> shift) & 3);
      res = (res << 2) | outputDigit(parity, digit);
      state ^= suffixTransform(parity, digit);
    }
    return res;
  }

  @Override
  public Z a(final Z n) {
    // Both endpoints of an orbit must fit in the signed representation.
    // A 63-bit input can map to a 64-bit output in the same quaternary block.
    if (n.bitLength() <= 62) {
      return Z.valueOf(hilbertIndex(n.longValueExact()));
    }
    Z res = Z.ZERO;
    int state = 0;
    for (int shift = (n.bitLength() - 1) & ~1; shift >= 0; shift -= 2) {
      final int parity = (shift >>> 1) & 1;
      final int digit = inputDigit(state, (n.testBit(shift + 1) ? 2 : 0) | (n.testBit(shift) ? 1 : 0));
      res = res.shiftLeft(2).add(outputDigit(parity, digit));
      state ^= suffixTransform(parity, digit);
    }
    return res;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
