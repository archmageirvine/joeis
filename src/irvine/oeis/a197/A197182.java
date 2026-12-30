package irvine.oeis.a197;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A197182 Number of partitions of n^2 into factorial parts.
 * @author Gregory Morse
 */
public class A197182 extends Sequence0 {

  private final List<List<Z>> mCounts = new ArrayList<>();
  private int mN = -1;

  // Parts are 1, k, k(k+1), ... . Sum over the weight left after removing the ones.
  private Z count(final int n, final int k) {
    if (n < k) {
      return Z.ONE;
    }
    if (mCounts.size() <= k - 2) {
      mCounts.add(new ArrayList<>());
    }
    final List<Z> row = mCounts.get(k - 2);
    final int limit = n / k;
    while (row.size() <= limit) {
      final int i = row.size();
      row.add(i == 0 ? Z.ONE : row.get(i - 1).add(count(i, k + 1)));
    }
    return row.get(limit);
  }

  @Override
  public Z next() {
    ++mN;
    return count(Math.multiplyExact(mN, mN), 2);
  }
}
