package irvine.oeis.a049;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A049333 Number of spanning trees in directed graph of spanning trees of the complete directed graph on n vertices.
 * @author Gregory Morse
 */
public class A049333 extends Sequence0 {

  private int mN = 0;

  @Override
  public Z next() {
    final int n = ++mN;
    // The first term corresponds to the one-vertex tree graph.
    if (n == 1) {
      return Z.ONE;
    }
    Z prod = Z.valueOf(n).pow(n - 1);
    // Each k-subset contributes eigenvalues n-k and n (the latter k-1 times)
    // with multiplicity (k-1)(n-1)^(n-k-1). Omit the zero eigenvalue for k=n.
    for (int k = 2; k < n; ++k) {
      final Z mult = Binomial.binomial(n, k).multiply(k - 1).multiply(Z.valueOf(n - 1).pow(n - k - 1));
      prod = prod.multiply(Z.valueOf(n).pow(k - 1).multiply(n - k).pow(mult));
    }
    return prod;
  }
}
