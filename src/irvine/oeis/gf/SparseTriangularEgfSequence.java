package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * An exponential or reciprocal of a series supported on triangular degrees.
 * @author Gregory Morse
 */
public class SparseTriangularEgfSequence extends Sequence0 {

  /** Weights and construction for the triangular degrees. */
  protected enum Kind {
    /** Exponential, with one cycle assigned to each permitted block. */
    CYCLE,
    /** Exponential, with unit weights on the labeled blocks. */
    SET,
    /** Exponential, with weights obtained using the factorial of the triangular index. */
    FACTORIAL,
    /** Reciprocal of the signed triangular exponential series. */
    RECIPROCAL,
    /** Reciprocal with superfactorial denominators. */
    SUPERFACTORIAL
  }

  private final Kind mKind;
  private final List<Z> mWeights = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();

  /**
   * Construct the series.
   * @param kind weights and construction
   */
  protected SparseTriangularEgfSequence(final Kind kind) {
    mKind = kind;
  }

  private Z weight(final int k, final int t) {
    switch (mKind) {
      case CYCLE:
        return Functions.FACTORIAL.z(t - 1);
      case FACTORIAL:
        return Functions.FACTORIAL.z(t).divide(Functions.FACTORIAL.z(k));
      case SUPERFACTORIAL:
        return Functions.FACTORIAL.z(t).divide(Functions.SUPERFACTORIAL.z(k));
      default:
        return Z.ONE;
    }
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    final boolean reciprocal = mKind == Kind.RECIPROCAL || mKind == Kind.SUPERFACTORIAL;
    for (int k = 1; (long) k * (k + 1) / 2 <= n; ++k) {
      final int t = (int) ((long) k * (k + 1) / 2);
      if (mWeights.size() < k) {
        mWeights.add(weight(k, t));
      }
      final Z c = reciprocal ? Binomial.binomial(n, t) : Binomial.binomial(n - 1, t - 1);
      final Z term = c.multiply(mWeights.get(k - 1)).multiply(mTerms.get(n - t));
      total = total.signedAdd(!reciprocal || (t & 1) != 0, term);
    }
    mTerms.add(total);
    return total;
  }
}
