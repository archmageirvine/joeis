package irvine.oeis.triangle;

import java.util.function.IntFunction;

import irvine.math.MemoryFunction2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Labeled sets of connected components subject to a size bound.
 * @author Gregory Morse
 */
public abstract class ComponentSizeTriangle extends BaseTriangle {

  private final IntFunction<Z> mCounts;
  private final boolean mUpper;
  private final MemoryFunction2<Integer, Z> mSets = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n == 0) {
        return Z.ONE;
      }
      // Choose the component containing label 1.
      Z sum = Z.ZERO;
      for (int j = mUpper ? 1 : k; j <= (mUpper ? Math.min(n, k) : n); ++j) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(mCounts.apply(j)).multiply(get(n - j, k)));
      }
      return sum;
    }
  };

  /**
   * Construct the triangle.
   * @param counts number of connected structures on a given number of labels
   * @param upper true for an upper bound, false for a lower bound
   */
  protected ComponentSizeTriangle(final IntFunction<Z> counts, final boolean upper) {
    super(1, 1, 1);
    mCounts = counts;
    mUpper = upper;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mSets.get(n, k);
  }
}
