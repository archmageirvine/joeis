package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403463 Number of indecomposable summands of the empty-triangle permutation of consecutive Gosper-Lafitte columns.
 * @author Sean A. Irvine
 */
public class A403463 extends Sequence0 {

  // After M. Jeremie Lafitte (Levitas)

  private int mN = -1;

  private static int[] xor(final int[] w, final int e) {
    final int[] res = new int[w.length];
    for (int i = 0; i < w.length; ++i) {
      res[i] = w[i] ^ e;
    }
    return res;
  }

  // The permutation places(p,q).
  static int[] places(final int p, final int q) {
    final int n = p + q;
    final int[] res = new int[n];
    int k = 0;
    for (int i = 0; i < p; ++i) {
      res[k++] = 1 + i * n / p;
    }
    res[k++] = n;
    for (int j = 1; j < q; ++j) {
      res[k++] = 1 + (j * n - 1) / q;
    }
    return res;
  }

  // Reorder A and B according to the permutation places.
  private static int[] star(final int[] a, final int[] b) {
    final int p = a.length;
    final int q = b.length;
    final int n = p + q;
    final int[] r = places(p, q);
    final int[] inverse = new int[n];
    for (int i = 0; i < n; ++i) {
      inverse[r[i] - 1] = i;
    }
    final int[] res = new int[n];
    for (int i = 0; i < n; ++i) {
      final int j = inverse[i];
      res[i] = j < p ? a[j] : b[j - p];
    }
    return res;
  }

  private static int[][] branch(final int[] a, final int[] b, final boolean flag) {
    final int[] c = star(a, b);
    if (flag) {
      return new int[][] {c, xor(b, a[0])};
    } else {
      return new int[][] {xor(a, a[0] ^ b[0]), c};
    }
  }

  static int[][] pair(final int n) {
    if (n == 0) {
      return new int[][] {{1}, {0}};
    }
    final int[][] p = pair((n - 1) / 2);
    return branch(p[0], p[1], (n + 1) % 2 == 1);
  }

  private static int[] ep(final int n) {
    final int[][] p = pair(n);
    final int[] a = p[0];
    final int[] b = p[1];
    final int na = a.length;
    final int nb = b.length;
    final int total = na + nb;
    final int[] u = new int[total];
    System.arraycopy(a, 0, u, 0, na);
    System.arraycopy(b, 0, u, na, nb);
    final int[] r = places(na, nb);

    // Count the entries different from 1.
    int count = 0;
    for (final int v : u) {
      if (v != 1) {
        ++count;
      }
    }

    // Inverse permutation restricted to entries != 1.
    final int[] inverse = new int[total];
    int index = 0;
    for (int j = 0; j < total; ++j) {
      if (u[j] != 1) {
        inverse[r[j] - 1] = ++index;
      }
    }
    final int[] res = new int[count];
    index = 0;
    for (int j = 0; j < total; ++j) {
      final int v = inverse[j];
      if (v != 0) {
        res[index++] = v;
      }
    }
    return res;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] p = ep(mN);
    int maximum = 0;
    int count = 0;
    for (int k = 0; k < p.length; ++k) {
      maximum = Math.max(maximum, p[k]);
      if (maximum == k + 1) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
