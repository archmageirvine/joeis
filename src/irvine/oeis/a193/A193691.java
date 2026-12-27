package irvine.oeis.a193;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A193691 Triangle T(n,k), n&gt;=0, 1&lt;=k&lt;=C(n), read by rows: T(n,k) = number of elements &lt;= k-th path in the poset of Dyck paths of semilength n ordered by inclusion.
 * @author Gregory Morse
 */
public class A193691 extends Sequence0 {

  // mPath[i] counts up-steps before the (i+1)-st down-step.
  private int[] mPath;

  private void advance() {
    if (mPath == null) {
      mPath = new int[0];
      return;
    }
    int k = mPath.length - 1;
    while (k >= 0 && mPath[k] == mPath.length) {
      --k;
    }
    if (k < 0) {
      mPath = new int[mPath.length + 1];
    } else {
      ++mPath[k];
    }
    for (int j = k + 1; j < mPath.length; ++j) {
      mPath[j] = j == 0 ? 1 : Math.max(j + 1, mPath[j - 1]);
    }
  }

  protected Z count(final boolean above) {
    final int n = mPath.length;
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int i = 0; i < n; ++i) {
      final int lo = above ? mPath[i] : i + 1;
      final int hi = above ? n : mPath[i];
      Z sum = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        sum = sum.add(counts[j]);
        counts[j] = j < lo || j > hi ? Z.ZERO : sum;
      }
    }
    return counts[n];
  }

  protected Z statistic(final int n) {
    return count(false);
  }

  @Override
  public Z next() {
    advance();
    return statistic(mPath.length);
  }
}
