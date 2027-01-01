package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A090285 Triangle T(n,k), 0&lt;=k&lt;=n, read by rows, defined by: T(n,k)=0 if k&gt;n, T(n,0) = A000108(n); T(n+1,k)= Sum_{j=0..n} T(n-j,k-1)*binomial(2j+1,j+1).
 * @author Gregory Morse
 */
public class A090285 extends Triangle {

  /** Construct the sequence. */
  public A090285() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Functions.CATALAN.z(n);
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(get(n - j - 1, k - 1).multiply(Functions.BINOMIAL.z(2L * j + 1, j + 1)));
    }
    return sum;
  }
}
