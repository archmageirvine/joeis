package irvine.math.lattice;

import irvine.math.z.Z;

/**
 * Translation sums over bounding boxes in growing square point grids.
 * @author Gregory Morse
 */
final class SquareSpanSum {

  private Z mCount = Z.ZERO;
  private Z mSpan = Z.ZERO;
  private Z mProduct = Z.ZERO;

  Z add(final int span, final Z count, final Z otherSpan) {
    // A box of spans r,s has (n-r)(n-s) placements. Group by max(r,s).
    mCount = mCount.add(count);
    mSpan = mSpan.add(count.multiply(span)).add(otherSpan);
    mProduct = mProduct.add(otherSpan.multiply(span));
    final long n = span + 1L;
    return mCount.multiply(n).subtract(mSpan).multiply(n).add(mProduct);
  }
}
