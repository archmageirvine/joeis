package irvine.oeis;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;

/**
 * Find the least odd multiplier giving a bounded cross-domain congruence.
 * @author Gregory Morse
 */
public final class BoundedCarrylessSearch {

  private final long mOrdinary;
  private final long mTaps;
  private final long mMask;
  private long mBest;

  private BoundedCarrylessSearch(final long ordinary, final long polynomial, final long limit) {
    mOrdinary = ordinary;
    mTaps = polynomial >>> 1;
    mMask = Long.highestOneBit(polynomial) - 1;
    mBest = limit + 1;
  }

  private boolean matches(final long carry, final long history) {
    // The current input bit makes the same contribution to parity
    // in both products; only the carry and earlier bits need comparison.
    return (carry & 1) == (Long.bitCount(history & mTaps) & 1);
  }

  private boolean finish(long carry, long history) {
    while (carry != 0 || history != 0) {
      if (!matches(carry, history)) {
        return false;
      }
      carry >>>= 1;
      history = (history << 1) & mMask;
    }
    return true;
  }

  private void visit(final long carry, final long history, final long word, final long bit) {
    if (bit < mBest - word && matches(carry, history)) {
      final long shifted = (history << 1) & mMask;
      visit(carry >>> 1, shifted, word, bit << 1);
      if (bit < mBest - word) {
        final long c = (carry + mOrdinary) >>> 1;
        final long h = (shifted | 1) & mMask;
        final long next = word | bit;
        if (finish(c, h)) {
          mBest = next;
        } else {
          visit(c, h, next, bit << 1);
        }
      }
    }
  }

  private long least(final long limit) {
    final long carry = mOrdinary >>> 1;
    final long history = mMask & 1;
    if (finish(carry, history)) {
      return 1;
    }
    visit(carry, history, 1, 2);
    return mBest <= limit ? mBest : 0;
  }

  /**
   * Find the least admissible odd carryless candidate.
   */
  public static Z leastOdd(final Z ordinary, final Z polynomial, final Z limit) {
    final int shift = ordinary.getLowestSetBit();
    if (shift != polynomial.getLowestSetBit() || limit.signum() <= 0) {
      return Z.ZERO;
    }
    final Z a = ordinary.shiftRight(shift);
    final Z b = polynomial.shiftRight(shift);
    if (a.equals(b)) {
      return Z.ONE;
    }
    if (a.bitLength() <= 61 && b.bitLength() <= 62 && limit.bitLength() <= 62) {
      final long bound = limit.longValueExact();
      return Z.valueOf(new BoundedCarrylessSearch(a.longValueExact(), b.longValueExact(), bound).least(bound));
    }
    for (Z i = Z.ONE; i.compareTo(limit) <= 0; i = i.add(2)) {
      if (a.multiply(i).equals(BinaryPolynomial.multiply(b, i))) {
        return i;
      }
    }
    return Z.ZERO;
  }
}
