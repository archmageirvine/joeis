package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * Sequences shifted by an iterated binomial transform.
 * @author Gregory Morse
 */
public class BinomialShiftSequence extends CachedSequence {

  private final int mIterations;
  private final boolean mRight;
  private final long[] mInitial;

  /**
   * Construct the sequence. The number of initial terms is the shift.
   * @param iterations number of transforms (negative for inverse transforms)
   * @param right whether the transform shifts the sequence right
   * @param initial initial terms
   */
  protected BinomialShiftSequence(final int iterations, final boolean right, final long... initial) {
    super(0);
    if (initial.length == 0) {
      throw new IllegalArgumentException();
    }
    mIterations = iterations;
    mRight = right;
    mInitial = initial.clone();
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < mInitial.length) {
      return Z.valueOf(mInitial[n]);
    }
    // The t-fold transform has weights C(r,k) * t^(r-k).
    // For a right shift solve for the last term instead of including it.
    final int r = mRight ? n : n - mInitial.length;
    Z sum = Z.ZERO;
    Z binomial = Z.ONE;
    for (int k = 0; k < r; ++k) {
      sum = sum.add(binomial.multiply(a(k))).multiply(mIterations);
      binomial = binomial.multiply(r - k).divide(k + 1);
    }
    return mRight ? a(n - mInitial.length).subtract(sum) : sum.add(a(r));
  }
}
