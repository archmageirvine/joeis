package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Powers of the exponential generating function for bounded-branching increasing forests.
 * @author Gregory Morse
 */
public class BoundedIncreasingForest extends Sequence0 {

  private final int mBound;
  private final int mPower;
  private final List<Z> mTrees = new ArrayList<>();
  private final MemoryFunctionInt2<Z> mBell = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n - k + 1; ++j) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(mTrees.get(j)).multiply(get(n - j, k - 1)));
      }
      return sum;
    }
  };
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param bound maximum number of children
   * @param power power of the EGF
   */
  protected BoundedIncreasingForest(final int bound, final int power) {
    mBound = bound;
    mPower = power;
    mTrees.add(Z.ZERO);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z trees = Z.ZERO;
    for (int k = 0; k <= Math.min(mBound, mN - 1); ++k) {
      trees = trees.add(mBell.get(mN - 1, k));
    }
    mTrees.add(trees);
    Z result = Z.ZERO;
    for (int k = 1; k <= Math.min(mPower, mN); ++k) {
      result = result.add(Binomial.binomial(mPower, k).multiply(Functions.FACTORIAL.z(k)).multiply(mBell.get(mN, k)));
    }
    return result;
  }
}
