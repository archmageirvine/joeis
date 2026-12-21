package irvine.oeis.triangle;

import java.util.function.IntUnaryOperator;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002212;

/**
 * Skew Dyck paths by number of distinguished primitive factors.
 * @author Gregory Morse
 */
public class SkewDyckFactorTriangle extends LambdaTable {

  /** Kinds of factors to mark. */
  protected enum Factor {
    /** Contains no left step. */
    DYCK,
    /** Contains a left step. */
    NON_DYCK,
    /** All up steps followed by all down steps. */
    PYRAMID
  }

  private final DirectSequence mPaths = DirectSequence.create(new A002212());
  private final Factor mFactor;
  private final MemoryFunction2<Integer, Z> mCounts = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k < 0 || k > n) {
        return Z.ZERO;
      }
      if (n == 0) {
        return Z.ONE;
      }
      // A first factor ending in L cannot be followed by another factor.
      Z sum = n > 1 && k == (mFactor == Factor.NON_DYCK ? 1 : 0) ? mPaths.a(n - 1) : Z.ZERO;
      for (int j = 0; j < n; ++j) {
        // Otherwise the first factor is U P D, with P of semilength j.
        final Z all = mPaths.a(j);
        final Z dyck = Functions.CATALAN.z(j);
        final Z marked = mFactor == Factor.PYRAMID ? Z.ONE : mFactor == Factor.DYCK ? dyck : all.subtract(dyck);
        sum = sum.add(marked.multiply(get(n - j - 1, k - 1))).add(all.subtract(marked).multiply(get(n - j - 1, k)));
      }
      return sum;
    }
  };

  /**
   * Construct the distribution.
   * @param offset sequence offset
   * @param last final column in each row
   * @param factor factor type
   */
  protected SkewDyckFactorTriangle(final int offset, final IntUnaryOperator last, final Factor factor) {
    super(offset, 0, n -> new Integer[] {0, last.applyAsInt(n)}, null);
    mFactor = factor;
    mLambda = mCounts::get;
  }
}
