package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A143359 Triangle read by rows, T(n,k) = number of symmetric ordered trees with n edges and root degree k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A143359 extends Triangle {

  /** Construct the sequence. */
  public A143359() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Binomial.binomial(n, n / 2);
    }
    // Remove the outermost mirrored pair of branches.
    if (k == 1) {
      return (n & 1) == 1 ? Functions.CATALAN.z((n - 1) / 2) : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = 0; 2 * j <= n - k; ++j) {
      sum = sum.add(Functions.CATALAN.z(j).multiply(get(n - 2 * j - 2, k - 2)));
    }
    return sum;
  }
}
