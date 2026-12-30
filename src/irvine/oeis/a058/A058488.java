package irvine.oeis.a058;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransformUtils;

/**
 * A058488 Total number of interior nodes in all essentially parallel series-parallel networks with n unlabeled edges, multiple edges not allowed.
 * @author Gregory Morse
 */
public class A058488 extends Sequence0 {

  // Moon's unordered compositions. Both lists include the single edge.
  private static final class Networks {
    private final ArrayList<Z> mCounts = new ArrayList<>();
    private final ArrayList<Z> mTotals = new ArrayList<>();

    private Networks() {
      mCounts.add(Z.ONE);
      mTotals.add(Z.ZERO);
    }
  }

  private final Networks mSeries = new Networks();
  private final Networks mParallel = new Networks();
  private final boolean mMultiple;
  private final boolean mEdges;
  private int mN = 0;

  /**
   * Construct a sequence of statistics on essentially parallel networks.
   * @param multiple allow multiple edges
   * @param edges count excess edges instead of interior vertices
   */
  protected A058488(final boolean multiple, final boolean edges) {
    mMultiple = multiple;
    mEdges = edges;
  }

  /** Construct the sequence. */
  public A058488() {
    this(false, false);
  }

  // At size n the multiset has no singleton component of size n.
  private Z count(final Networks parts, final boolean simple) {
    if (!simple) {
      return EulerTransformUtils.eulerTransform(parts.mCounts, mN);
    }
    // Replace the single edge factor 1/(1-x) by 1+x.
    final ArrayList<Z> counts = new ArrayList<>(parts.mCounts);
    if (mN == 2) {
      counts.add(Z.ZERO);
    }
    counts.set(1, counts.get(1).subtract(1));
    return EulerTransformUtils.eulerTransform(counts, mN);
  }

  private Z multisets(final int size) {
    return size < 2 ? Z.ONE : mSeries.mCounts.get(size - 1).add(mParallel.mCounts.get(size - 1));
  }

  private Z total(final Networks parts, final Z count, final boolean series) {
    // Differentiate the multiset product. A series of k parts adds k-1 vertices.
    final boolean joins = series && !mEdges;
    Z sum = joins ? count.negate() : Z.ZERO;
    for (int d = 1; d < mN; ++d) {
      final Z weight = parts.mTotals.get(d - 1).add(joins ? parts.mCounts.get(d - 1) : Z.ZERO);
      if (!weight.isZero()) {
        for (int i = d; i <= mN; i += d) {
          sum = sum.add(weight.multiply(multisets(mN - i)));
        }
      }
    }
    if (!series && mEdges) {
      // The second and each subsequent copy of the single edge contributes one.
      for (int i = 2; i <= mN; ++i) {
        sum = sum.add(multisets(mN - i));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    // The table begins at index 0 with the one-edge network.
    if (++mN == 1) {
      return Z.ZERO;
    }
    final Z series = count(mParallel, false);
    final Z parallel = count(mSeries, !mMultiple);
    mSeries.mTotals.add(total(mParallel, series, true));
    final Z result = total(mSeries, parallel, false);
    mParallel.mTotals.add(result);
    mSeries.mCounts.add(series);
    mParallel.mCounts.add(parallel);
    return result;
  }
}
