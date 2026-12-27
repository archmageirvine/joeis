package irvine.oeis.a346;

import irvine.math.MemoryFunctionInt3;
import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.group.NilpotentMatrixCounts;
import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A346201 Triangular array read by rows. T(n,k) is the number of n X n matrices over GF(2) such that the sum of the dimensions of their eigenspaces taken over all eigenvalues is k, 0 &lt;= k &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A346201 extends Triangle {

  private final int mQ;
  private final MatrixPrimaryCounts mNoEigenvalues;
  private final NilpotentMatrixCounts mNilpotent;
  private final SubspaceDecompositions mDecompositions;
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int labels) {
      if (labels == 0) {
        Z sum = Z.ZERO;
        if (k == 0) {
          for (final Z value : mNoEigenvalues.row(n)) {
            sum = sum.add(value);
          }
        }
        return sum;
      }
      Z sum = Z.ZERO;
      for (int d = 0; d <= n; ++d) {
        Z weight = Z.ZERO;
        for (int r = Math.max(0, k - (n - d)); r <= Math.min(k, d); ++r) {
          final Z local = mNilpotent.rank(d, d - r);
          if (!local.isZero()) {
            weight = weight.add(local.multiply(get(n - d, k - r, labels - 1)));
          }
        }
        sum = sum.add(mDecompositions.split(n, d).multiply(weight));
      }
      return sum;
    }
  };

  /** Construct the sequence. */
  public A346201() {
    this(2);
  }

  /**
   * Choose the field.
   * @param q field order
   */
  protected A346201(final int q) {
    mQ = q;
    mNoEigenvalues = new MatrixPrimaryCounts(q, MatrixPrimaryCounts.Mode.ALL, 2, Integer.MAX_VALUE);
    mNilpotent = new NilpotentMatrixCounts(q);
    mDecompositions = new SubspaceDecompositions(q);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.get(n, k, mQ);
  }
}
