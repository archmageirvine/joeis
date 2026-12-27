package irvine.oeis.a124;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A124834 Triangle, read by rows, where the g.f. of column k, C_k(x), is equal to the product: C_k(x) = Product_{k=0..n} 1/(1 - binomial(n,k)*x).
 * @author Gregory Morse
 */
public class A124834 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    final Z[] p = new Z[n - k + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    for (int j = 0; j <= k; ++j) {
      final Z c = Binomial.binomial(k, j);
      for (int i = 1; i < p.length; ++i) {
        p[i] = p[i].add(p[i - 1].multiply(c));
      }
    }
    return p[n - k];
  }
}
