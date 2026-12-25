package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Connected-component assembly counts for endofunctions.
 * @author Gregory Morse
 */
public class EndofunctionCycleTriangle extends Sequence0 {

  private final boolean mFixed;
  private int mN = 0;
  private int mK = 0;
  private final MemoryFunction1<Z> mLongCycles = new MemoryFunction1<>() {
    @Override
    protected Z compute(final int n) {
      return longCycles(n);
    }
  };
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k < 0 || k > n / 2) {
        return Z.ZERO;
      }
      if (n == 0) {
        return Z.ONE;
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        final Z rooted = Z.valueOf(j).pow(j - 1);
        final Z cycles = mLongCycles.get(j);
        final Z unmarked = mFixed ? cycles : rooted;
        final Z marked = mFixed ? (j == 1 ? Z.ZERO : rooted) : cycles;
        final Z a = unmarked.multiply(get(n - j, k));
        final Z contribution = k == 0 ? a : a.add(marked.multiply(get(n - j, k - 1)));
        total = total.add(Binomial.binomial(n - 1, j - 1).multiply(contribution));
      }
      return total;
    }
  };

  /**
   * Choose the counted component type.
   * @param fixed mark nonisolated fixed points and disallow isolated ones
   */
  protected EndofunctionCycleTriangle(final boolean fixed) {
    mFixed = fixed;
  }

  private static Z longCycles(final int n) {
    if (n < 2) {
      return Z.ZERO;
    }
    Z count = Z.ZERO;
    final Z factorial = Functions.FACTORIAL.z(n - 1);
    final Z base = Z.valueOf(n);
    for (int j = 0; j <= n - 2; ++j) {
      count = count.add(factorial.divide(Functions.FACTORIAL.z(j)).multiply(base.pow(j)));
    }
    return count;
  }

  @Override
  public Z next() {
    final Z result = mCounts.get(mN, mK++);
    if (mK > mN / 2) {
      ++mN;
      mK = 0;
    }
    return result;
  }
}
