package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A364463 Number of subsets of {1..n} with elements disjoint from first differences of elements.
 * @author Gregory Morse
 */
public class A364463 extends Sequence0 {

  private int mN = -1;

  private Z count(final boolean[] used, final int last) {
    final int left = mN - last;
    if (left <= last) {
      // No new element can be a future difference. Count suffixes
      // as compositions using any gaps outside the current subset.
      final Z[] ways = new Z[left + 1];
      ways[0] = Z.ONE;
      for (int k = 1; k <= left; ++k) {
        Z sum = Z.ONE;
        for (int d = 1; d <= k; ++d) {
          if (!used[d]) {
            sum = sum.add(ways[k - d]);
          }
        }
        ways[k] = sum;
      }
      return ways[left];
    }
    Z sum = Z.ONE;
    for (int d = 1; d <= left; ++d) {
      if (!used[d]) {
        used[last + d] = true;
        sum = sum.add(count(used, last + d));
        used[last + d] = false;
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(new boolean[++mN + 1], 0);
  }
}
