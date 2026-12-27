package irvine.oeis.a063;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A063415 Triangle of coefficients of di-Boustrophedon transform (see A063179) read by rows: Let the original sequence be (U0,U1,...) and the transformed sequence (V0,V2,...), then Vn is a linear combination of U0,...,Un. T(n,m) is the coefficient that goes with Um to get Vn.
 * @author Gregory Morse
 */
public class A063415 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    // Apply the transform to the k-th unit vector, storing each diagonal
    // in the direction in which it was filled.
    Z[] prev = null;
    Z[] row = new Z[k + 1];
    Arrays.fill(row, Z.ONE);
    for (int d = k + 1; d <= n; ++d) {
      final Z[] next = new Z[d + 1];
      next[0] = Z.ZERO;
      for (int i = 1; i <= d; ++i) {
        next[i] = next[i - 1].add(row[d - i]);
        if (prev != null && i >= 2) {
          next[i] = next[i].add(prev[i - 2]);
        }
      }
      prev = row;
      row = next;
    }
    return row[n];
  }
}
