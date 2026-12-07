package irvine.oeis.a402;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402361 a(n) is the least number of prime factors, counted with multiplicity, of a positive integer having exactly n unordered factorizations into squarefree integers greater than 1.
  * @author Sean A. Irvine
 */
public class A402361 extends Sequence1 {

  // After Felix Huber, cf. A402360

  private int mN = 0;
  private int mBest;

  private Z f(final int[] e) {
    return A402360.f(e);
  }

  private void search(final int[] s, final int r) {
    final int k = s.length;
    final int start = k == 0 ? 1 : s[k - 1];
    final int end;
    if (k == r - 1) {
      int sum = 0;
      for (final int v : s) {
        sum += v;
      }
      end = sum;
    } else {
      end = mN - 1;
    }

    for (int j = start; j <= end; ++j) {
      final int[] e = new int[r];
      for (int i = 0; i < r - k; ++i) {
        e[i] = j;
      }
      for (int i = 0; i < k; ++i) {
        e[r - 1 - i] = s[i];
      }
      final Z v = f(e);
      if (v.compareTo(mN) > 0) {
        break;
      }
      if (k < r - 1) {
        final int[] next = Arrays.copyOf(s, k + 1);
        next[k] = j;
        search(next, r);
      } else if (v.equals(mN)) {
        int sum = 0;
        for (final int x : e) {
          sum += x;
        }
        mBest = Math.min(mBest, sum);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    // Initial vector [n-1,n-1].
    mBest = 2 * (mN - 1);
    for (int r = 3; ; ++r) {
      final int[] ones = new int[r];
      Arrays.fill(ones, 1);
      if (f(ones).compareTo(mN) > 0) {
        break;
      }
      search(new int[0], r);
    }
    return Z.valueOf(mBest);
  }
}
