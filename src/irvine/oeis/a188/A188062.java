package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A188062 Triangle of the value of Bell polynomials of the second kind B(n,m)(6,30,120,360,720,720) in row n, column m.
 * @author Gregory Morse
 */
public class A188062 extends LambdaTriangle {

  /** Construct the sequence. */
  public A188062() {
    super(1, 1, 1, A188062::entry);
  }

  private static Z entry(final int n, final int m) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= m; ++k) {
      sum = sum.signedAdd(((m - k) & 1) == 0, Binomial.binomial(m, k).multiply(Binomial.binomial(6L * k, n)));
    }
    return sum.multiply(Functions.FACTORIAL.z(n)).divide(Functions.FACTORIAL.z(m));
  }
}
