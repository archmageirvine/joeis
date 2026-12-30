package irvine.oeis.a377;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A377763 Triangular array read by rows.  T(n,k) is the number of partial functions f on [n] such that there are exactly k points in [n] that are neither in the domain of f nor in the image of f, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A377763 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k > 0) {
      return Binomial.binomial(n, k).multiply(get(n - k, 0));
    }
    // Remove partial functions with one or more unused points.
    Z total = Z.valueOf(n + 1).pow(n);
    for (int j = 0; j < n; ++j) {
      total = total.subtract(Binomial.binomial(n, j).multiply(get(j, 0)));
    }
    return total;
  }
}
