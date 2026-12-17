package irvine.oeis.array;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Paths decrementing a nonempty subset of coordinates by one at each step.
 * @author Gregory Morse
 */
public class DecrementPaths extends UpperLeftTriangle {

  private final boolean mBorder;

  /**
   * Construct the array.
   * @param border stop at the first zero rather than at the origin
   */
  public DecrementPaths(final boolean border) {
    super(0);
    hasRAM(true);
    mBorder = border;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k == 0 || n == 0) {
      return Z.ONE;
    }
    // With empty steps allowed, each coordinate independently chooses
    // n step positions to reach zero, or fewer than n to stay positive.
    final int limit = Math.multiplyExact(k, mBorder ? n - 1 : n);
    final Z[] counts = new Z[limit + 1];
    Z partial = Z.ONE;
    for (int j = 0; j <= limit; ++j) {
      counts[j] = (mBorder ? partial : Binomial.binomial(j, n)).pow(k);
      if (mBorder) {
        partial = partial.multiply2().subtract(Binomial.binomial(j, n - 1));
      }
    }
    // Forward differences remove the empty steps by inclusion-exclusion.
    Z sum = Z.ZERO;
    for (int j = limit; j >= 0; --j) {
      sum = sum.add(counts[0]);
      for (int i = 0; i < j; ++i) {
        counts[i] = counts[i + 1].subtract(counts[i]);
      }
    }
    // Each interior node of the path tree has 2^k - 1 children.
    return mBorder ? sum.multiply(Z.ONE.shiftLeft(k).subtract(2)).add(1) : sum;
  }
}
