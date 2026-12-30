package irvine.oeis.a355;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A355635 Triangle read by rows. Row n gives the coefficients of Product_{k=0..n-1} (x - binomial(n-1,k)) expanded in decreasing powers of x, with row 0 = {1}.
 * @author Gregory Morse
 */
public class A355635 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    final Z[] c = new Z[k + 1];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    for (int i = 0; i < n; ++i) {
      final Z b = Binomial.binomial(n - 1, i);
      for (int j = Math.min(k, i + 1); j > 0; --j) {
        c[j] = c[j].subtract(b.multiply(c[j - 1]));
      }
    }
    return c[k];
  }
}
