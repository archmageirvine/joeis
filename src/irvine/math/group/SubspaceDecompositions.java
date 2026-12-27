package irvine.math.group;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts of ordered direct sum decompositions of a vector space over a finite field.
 * @author Gregory Morse
 */
public final class SubspaceDecompositions {

  private final int mQ;
  private final MemoryFunctionInt2<Z> mSplits = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      return Binomial.gaussianBinomial(n, k, mQ).multiply(Z.valueOf(mQ).pow((long) k * (n - k)));
    }
  };
  private final MemoryFunctionInt2<Z> mAll = counter(0);
  private final MemoryFunctionInt2<Z> mNonempty = counter(1);

  /**
   * Choose the order of the field.
   * @param q field order
   */
  public SubspaceDecompositions(final int q) {
    mQ = q;
  }

  private MemoryFunctionInt2<Z> counter(final int minimum) {
    return new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int parts) {
        if (parts == 0) {
          return n == 0 ? Z.ONE : Z.ZERO;
        }
        Z sum = Z.ZERO;
        for (int k = minimum; k <= n - (parts - 1) * minimum; ++k) {
          sum = sum.add(split(n, k).multiply(get(n - k, parts - 1)));
        }
        return sum;
      }
    };
  }

  /**
   * Count decompositions into a k-dimensional subspace and its complement.
   * @param n ambient dimension
   * @param k dimension of the first subspace
   * @return the number of ordered splittings
   */
  public Z split(final int n, final int k) {
    return mSplits.get(n, k);
  }

  /**
   * Count ordered decompositions into a specified number of summands.
   * @param n ambient dimension
   * @param parts number of summands
   * @param nonempty whether each summand must have positive dimension
   * @return the number of decompositions
   */
  public Z count(final int n, final int parts, final boolean nonempty) {
    return (nonempty ? mNonempty : mAll).get(n, parts);
  }
}
