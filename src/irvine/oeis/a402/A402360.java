package irvine.oeis.a402;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402360 a(n) is the least positive integer having exactly n unordered factorizations into squarefree integers greater than 1.
 * @author Sean A. Irvine
 */
public class A402360 extends Sequence1 {

  // After Felix Huber

  private int mN = 0;
  private Z mBest;

  static Z f(final int[] e) {
    final int r = e.length;
    if (r < 3) {
      return r == 2 ? Z.valueOf(Math.min(e[0], e[1]) + 1) : Z.ONE;
    }
    // b[i] = product of (e[j] + 1), for j < i
    final int[] b = new int[r + 1];
    b[0] = 1;
    for (int i = 0; i < r; ++i) {
      b[i + 1] = b[i] * (e[i] + 1);
    }
    final int m = b[r];
    final Z[] c = new Z[m];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    // Iterate over all nonempty subsets of {0,...,r-1}.
    for (long s = 1; s < (1L << r); ++s) {
      final int[] selected = new int[r];
      int count = 0;
      int k = 0;
      for (int i = 0; i < r; ++i) {
        if ((s & (1L << i)) != 0) {
          selected[count++] = i;
          k += b[i];
        }
      }
      for (int j = k; j < m; ++j) {
        boolean valid = true;
        for (int h = 0; h < count; ++h) {
          final int i = selected[h];
          if ((j / b[i]) % (e[i] + 1) == 0) {
            valid = false;
            break;
          }
        }
        if (valid) {
          c[j] = c[j].add(c[j - k]);
        }
      }
    }
    return c[m - 1];
  }

  private Z primeProduct(final int[] e) {
    Z prod = Z.ONE;
    for (int i = 0; i < e.length; ++i) {
      prod = prod.multiply(Functions.PRIME.z(i + 1).pow(e[i]));
    }
    return prod;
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
      if (v.compareTo(Z.valueOf(mN)) > 0) {
        break;
      }
      if (k < r - 1) {
        final int[] next = Arrays.copyOf(s, k + 1);
        next[k] = j;
        search(next, r);
      } else if (v.equals(Z.valueOf(mN))) {
        final Z candidate = primeProduct(e);
        if (candidate.compareTo(mBest) < 0) {
          mBest = candidate;
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }

    // The initial two-element vector [n-1,n-1].
    mBest = Z.TWO.pow(mN - 1).multiply(Z.THREE.pow(mN - 1));
    for (int r = 3; ; ++r) {
      final int[] ones = new int[r];
      Arrays.fill(ones, 1);
      if (f(ones).compareTo(Z.valueOf(mN)) > 0) {
        break;
      }
      search(new int[0], r);
    }
    return mBest;
  }
}
