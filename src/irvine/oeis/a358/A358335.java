package irvine.oeis.a358;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A358335 Number of integer compositions of n whose parts have weakly decreasing numbers of prime factors (with multiplicity).
 * @author Gregory Morse
 */
public class A358335 extends Sequence0 {

  private final Function1 mStatistic;
  private final boolean mEqual;
  private final List<List<Integer>> mParts = new ArrayList<>();
  private final List<List<Z>> mCounts = new ArrayList<>();
  private int mN = -1;

  protected A358335(final Function1 statistic, final boolean equal) {
    mStatistic = statistic;
    mEqual = equal;
  }

  /** Construct the sequence. */
  public A358335() {
    this(Functions.BIG_OMEGA, false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int r = mStatistic.i(mN);
    while (mParts.size() <= r) {
      mParts.add(new ArrayList<>());
      final List<Z> row = new ArrayList<>();
      row.add(Z.ONE);
      for (int j = 1; j < mN; ++j) {
        row.add(mEqual ? Z.ZERO : mCounts.get(mCounts.size() - 1).get(j));
      }
      mCounts.add(row);
    }
    mParts.get(r).add(mN);
    // Prepend a part from the highest permitted class, or omit that class.
    Z sum = Z.ZERO;
    for (int k = 0; k < mParts.size(); ++k) {
      final List<Z> row = mCounts.get(k);
      Z count = mEqual ? Z.ZERO : sum;
      for (final int part : mParts.get(k)) {
        count = count.add(row.get(mN - part));
      }
      row.add(count);
      sum = mEqual ? sum.add(count) : count;
    }
    return sum;
  }
}
