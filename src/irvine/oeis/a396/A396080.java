package irvine.oeis.a396;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A396080 Number of rooted trees with total node weight n where nodes have positive integer weights and no node has the same weight as its parent node.
 * @author Sean A. Irvine
 */
public class A396080 extends Sequence0 {

  private final List<EulerTransform> mForests = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();

  protected Z count(final int n, final int weight) {
    return weight > n ? Z.ZERO : mRows.get(n)[weight];
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    if (n > 0) {
      // At a root of weight n, children form a multiset excluding roots of weight n.
      mForests.add(new EulerTransform(new LambdaSequence(1, k -> count(k.intValue(), 0).subtract(count(k.intValue(), n))), 1));
    }
    row[0] = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      row[j] = mForests.get(j - 1).next();
      row[0] = row[0].add(row[j]);
    }
    mRows.add(row);
    return row[0];
  }
}
