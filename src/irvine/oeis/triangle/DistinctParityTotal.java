package irvine.oeis.triangle;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Count or sum the parts of specified parity over distinct partitions.
 * @author Gregory Morse
 */
public class DistinctParityTotal extends Sequence0 {

  private final boolean mEven;
  private final boolean mWeighted;
  private final ArrayList<Z> mWeights = new ArrayList<>();

  /**
   * Construct the totals.
   * @param even true to select even parts, false for odd parts
   * @param weighted true to weight each part by its size
   */
  protected DistinctParityTotal(final boolean even, final boolean weighted) {
    mEven = even;
    mWeighted = weighted;
  }

  private Z coefficient(final int n) {
    final int w = mWeighted ? 1 : 0;
    if (mEven) {
      if ((n & 1) != 0) {
        return Z.ZERO;
      }
      // Only divisors 2d contribute; cancellation depends on n/(2d).
      Z t = Functions.SIGMA.z(w, n / 2);
      if ((n & 3) == 0) {
        t = t.subtract(Functions.SIGMA.z(w, n / 4).multiply2());
      }
      return mWeighted ? t.multiply2() : t;
    }
    // All odd divisors have quotients of the same parity as n.
    final Z t = Functions.SIGMA.z(w, n >>> Integer.numberOfTrailingZeros(n));
    return (n & 1) == 0 ? t.negate() : t;
  }

  @Override
  public Z next() {
    final int n = mWeights.size();
    mWeights.add(n == 0 ? Z.ZERO : coefficient(n));
    Z sum = Z.ZERO;
    for (int k = mEven ? 2 : 1; k <= n; k += mEven ? 2 : 1) {
      sum = sum.add(mWeights.get(k).multiply(Functions.DISTINCT_PARTITIONS.z(n - k)));
    }
    return sum;
  }
}
