package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402845 Minimum number of integers in {1..n} that do not have a unique representation as x + y with x, y in S and x &lt;= y, over all subsets S of {1..n}.
 * @author Sean A. Irvine
 */
public class A402845 extends Sequence1 {

  // After Puneeth Kompally

  private int mN = 0;

  private int search(final int n, final int x, final int[] a, final int len, final int[] ways, final int best) {
    final int lim;
    if (len == 0) {
      lim = Math.min(n, 2 * x - 1);
    } else {
      lim = Math.min(n, x + a[0] - 1);
    }
    int bad = 0;
    for (int k = 1; k <= n; ++k) {
      if (ways[k] >= 2 || (k <= lim && ways[k] == 0)) {
        ++bad;
      }
    }
    if (bad >= best) {
      return best;
    }
    if (lim >= n) {
      return bad;
    }
    // Option 1: include x.
    a[len] = x;
    for (int i = 0; i <= len; ++i) {
      final int s = a[i] + x;
      if (s <= n) {
        ++ways[s];
      }
    }
    final int withX = search(n, x + 1, a, len + 1, ways, best);
    // Undo the contributions.
    for (int i = 0; i <= len; ++i) {
      final int s = a[i] + x;
      if (s <= n) {
        --ways[s];
      }
    }
    // Option 2: skip x.
    return search(n, x + 1, a, len, ways, withX);
  }

  @Override
  public Z next() {
    ++mN;
    final int[] ways = new int[mN + 1];
    final int[] a = new int[mN + 1];
    return Z.valueOf(search(mN, 1, a, 0, ways, mN));
  }
}
