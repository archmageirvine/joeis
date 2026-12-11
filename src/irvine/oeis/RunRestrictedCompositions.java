package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts compositions with weights on their maximal equal-part runs.
 * @author Gregory Morse
 */
public class RunRestrictedCompositions extends AbstractSequence {

  /** Weight of a maximal run. */
  @FunctionalInterface
  public interface RunWeight {
    /**
     * Number of decorations of a run.
     * @param part positive part size
     * @param length positive run length
     * @return the weight, zero if forbidden
     */
    Z count(int part, int length);
  }

  // The formal series R/(1+R) for one part size, before substituting x^part.
  private static final class RunSeries {
    private final List<Z> mR = new ArrayList<>(Collections.singletonList(Z.ZERO));
    private final List<Z> mQuotient = new ArrayList<>(Collections.singletonList(Z.ZERO));

    private Z coefficient(final int part, final int length, final RunWeight weight) {
      while (mQuotient.size() <= length) {
        final int n = mQuotient.size();
        final Z r = weight.count(part, n);
        mR.add(r);
        Z q = r;
        for (int j = 1; j < n; ++j) {
          final Z factor = mR.get(j);
          if (!factor.isZero()) {
            final Z other = mQuotient.get(n - j);
            if (!other.isZero()) {
              q = q.subtract(Z.ONE.equals(factor) ? other : factor.multiply(other));
            }
          }
        }
        mQuotient.add(q);
      }
      return mQuotient.get(length);
    }
  }

  private final RunWeight mWeight;
  private final List<RunSeries> mRunSeries = new ArrayList<>(Collections.singletonList(null));
  private final List<Z> mKernel = new ArrayList<>(Collections.singletonList(Z.ZERO));
  private final List<Z> mCounts = new ArrayList<>(Collections.singletonList(Z.ONE));
  private int mN;

  /**
   * Define the weight of each possible maximal run.
   * @param offset first sequence index
   * @param weight decorations of a run
   */
  protected RunRestrictedCompositions(final int offset, final RunWeight weight) {
    super(offset);
    mN = offset - 1;
    mWeight = weight;
  }

  private void append(final int n) {
    mRunSeries.add(new RunSeries());
    Z coefficient = Z.ZERO;
    for (int p = 1; p <= n / p; ++p) {
      if (n % p == 0) {
        final int q = n / p;
        coefficient = coefficient.add(mRunSeries.get(p).coefficient(p, q, mWeight));
        if (p != q) {
          coefficient = coefficient.add(mRunSeries.get(q).coefficient(q, p, mWeight));
        }
      }
    }
    mKernel.add(coefficient);
    // Let F count all words of maximal runs and F_p those starting with p.
    // Consecutive runs have different parts, so F_p=R_p*(F-F_p).
    // Therefore F=1+sum F_p=1/(1-sum R_p/(1+R_p)).
    Z count = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Z value = mKernel.get(j);
      if (!value.isZero()) {
        count = count.add(value.multiply(mCounts.get(n - j)));
      }
    }
    mCounts.add(count);
  }

  @Override
  public Z next() {
    ++mN;
    while (mCounts.size() <= mN) {
      append(mCounts.size());
    }
    return mCounts.get(mN);
  }
}
