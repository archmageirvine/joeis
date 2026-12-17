package irvine.oeis.recur;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Recurrences summing quotients of earlier terms, with rounding before or after summation.
 * @author Gregory Morse
 */
public class QuotientSumSequence extends CachedSequence {

  /** Choice of numerator and denominator indices. */
  protected enum Mode {
    /** Use the previous term for every numerator. */
    PREVIOUS,
    /** Pair terms in reverse order. */
    REVERSE,
    /** Pair terms in reverse order using only odd denominator indices. */
    ODD
  }

  private final Z mFirst;
  private final Z mSecond;
  private final Mode mMode;
  private final boolean mFloorEach;

  /**
   * Construct the sequence.
   * @param first first term
   * @param second second term
   * @param mode choice of indices
   * @param floorEach take the integer part of each quotient rather than the sum
   */
  protected QuotientSumSequence(final long first, final long second, final Mode mode, final boolean floorEach) {
    super(1);
    mFirst = Z.valueOf(first);
    mSecond = Z.valueOf(second);
    mMode = mode;
    mFloorEach = floorEach;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return n == 1 ? mFirst : mSecond;
    }
    final int step = mMode == Mode.ODD ? 2 : 1;
    // Each truncated quotient loses less than one unit at the chosen scale.
    final int bits = mFloorEach ? 0 : 64;
    Z lower = Z.ZERO;
    for (int k = 1; k < n; k += step) {
      final Z num = a(mMode == Mode.PREVIOUS ? n - 1 : n - k);
      final Z den = a(k);
      lower = lower.add(num.shiftLeft(bits).divide(den));
    }
    final Z floor = lower.shiftRight(bits);
    if (mFloorEach || floor.equals(lower.add(n - 1).shiftRight(bits))) {
      return floor;
    }
    // The interval crosses an integer boundary. Resolve it exactly.
    Q sum = Q.ZERO;
    for (int k = 1; k < n; k += step) {
      sum = sum.add(new Q(a(mMode == Mode.PREVIOUS ? n - 1 : n - k), a(k)));
    }
    return sum.toZ();
  }
}
