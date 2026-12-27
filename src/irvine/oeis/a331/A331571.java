package irvine.oeis.a331;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.q.Q;
import irvine.math.set.Tricoverings;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a188.A188445;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A331571 Array read by antidiagonals: A(n,k) is the number of binary matrices with k columns and any number of distinct nonzero rows with n ones in every column and columns in nonincreasing lexicographic order.
 * @author Sean A. Irvine
 */
public class A331571 extends A188445 {

  // After Andrew Howroyd
  {
    setOffset(0);
  }

  private int mN = -1;
  private int mM = 0;

  protected Q d(final int[] p, final int n, final int k) {
    final int[] c = new int[n + 1];
    IntegerPartition.toCountForm(p, c);
    final WeighTransformSequence w = new WeighTransformSequence(new FiniteSequence(c));
    for (int j = 0; j < n; ++j) {
      w.next();
    }
    final Z t = w.next();
    return new Q(Binomial.binomial(t.add(k - 1), k), PartitionUtils.per(c));
  }

  private final Tricoverings mTriples = new Tricoverings(true);
  private final List<Z> mCounts = new ArrayList<>();

  @Override
  protected Z ordered(final int n, final int k) {
    if (n != 3) {
      return super.ordered(n, k);
    }
    while (mCounts.size() <= k) {
      int r = 0;
      Z sum = Z.ZERO;
      for (final Z c : mTriples.row(mCounts.size())) {
        sum = sum.add(c.multiply(Functions.FACTORIAL.z(r++)));
      }
      mCounts.add(sum);
    }
    return mCounts.get(k);
  }

  @Override
  protected Z t(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    // A permutation with j cycles identifies the columns in each cycle.
    // Row order is fixed, so the resulting rows are still distinct.
    Z sum = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      sum = sum.add(ordered(n, j).multiply(Functions.STIRLING1.z(k, j).abs()));
    }
    return sum.divide(Functions.FACTORIAL.z(k));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM, mN - mM);
  }
}
