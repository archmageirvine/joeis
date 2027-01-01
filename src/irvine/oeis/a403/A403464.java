package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403464 Number of indecomposable summands of the filled-triangle permutation of consecutive Gosper-Lafitte columns.
 * @author Sean A. Irvine
 */
public class A403464 extends Sequence1 {

  // After M. Jeremie Lafitte (Levitas)

  private int mN = -1;

  private static int[] ip(final int n) {
    final int[][] p = A403463.pair(n);
    final int[] a = p[0];
    final int[] b = p[1];
    final int na = a.length;
    final int total = na + b.length;

    final int[] u = new int[total];
    System.arraycopy(a, 0, u, 0, na);
    System.arraycopy(b, 0, u, na, b.length);

    final int[] r = A403463.places(na, b.length);

    // Select R[j] for which U[j] is nonzero.
    // Record the original index in the selected vector.
    final int[] position = new int[total + 1];
    int count = 0;
    for (int j = 0; j < total; ++j) {
      if (u[j] != 0) {
        position[r[j]] = ++count;
      }
    }

    // Return the permutation of indices sorting the selected values.
    final int[] res = new int[count];
    int k = 0;
    for (int v = 1; v <= total; ++v) {
      if (position[v] != 0) {
        res[k++] = position[v];
      }
    }
    return res;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] p = ip(mN);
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
