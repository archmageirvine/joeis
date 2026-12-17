package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403281 Triangle read by rows: T(n,k) is the number of cographs on n unlabeled vertices with independence number k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A403281 extends Sequence1 {

  private final List<Z[]> mConnected = new ArrayList<>();
  private final List<Z[]> mDisconnected = new ArrayList<>();
  private final List<Z[]> mAll = new ArrayList<>();
  private int mK = 0;
  {
    mAll.add(new Z[] {Z.ONE});
    mConnected.add(new Z[] {Z.ZERO});
    mDisconnected.add(new Z[] {Z.ZERO});
  }

  private Z[] row(final int n) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  private void step() {
    // A disconnected cograph is a multiset of connected ones (sum of
    // independence numbers); a join uses the maximum instead. Use the
    // logarithmic derivative of each multiset product, omitting size n.
    final int n = mAll.size();
    final Z[] unions = row(n);
    final Z[] joins = row(n);
    final Z[] all = row(n);
    for (int i = 1; i < n; ++i) {
      final Z[] c = mConnected.get(i);
      final Z[] d = mDisconnected.get(i);
      for (int r = 1; r * i <= n; ++r) {
        final int m = n - r * i;
        final Z[] rest = mAll.get(m);
        Z left = Z.ZERO;
        Z right = rest[0];
        for (int k = 1; k <= n; ++k) {
          if (k <= i) {
            left = left.add(d[k]);
            final Z weight = c[k].multiply(i);
            for (int j = 0; j <= m; ++j) {
              unions[r * k + j] = unions[r * k + j].add(weight.multiply(rest[j]));
            }
          }
          if (k <= m) {
            right = right.add(rest[k]);
          }
          joins[k] = joins[k].add(left.multiply(right).multiply(i));
        }
      }
    }
    for (int k = n; k > 0; --k) {
      joins[k] = joins[k].subtract(joins[k - 1]).divide(n);
      unions[k] = unions[k].divide(n);
      all[k] = joins[k].add(unions[k]);
    }
    if (n == 1) {
      // A singleton is allowed as a child of either operation.
      joins[1] = Z.ONE;
      unions[1] = Z.ONE;
      all[1] = Z.ONE;
    }
    mAll.add(all);
    mConnected.add(joins);
    mDisconnected.add(unions);
  }

  @Override
  public Z next() {
    if (++mK == mAll.size()) {
      step();
      mK = 1;
    }
    return mAll.get(mAll.size() - 1)[mK];
  }
}
