package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A143505 Triangle of coefficients of the polynomials x^(n - 1)*A(n,x + 1/x), where A(n,x) are the Eulerian polynomials of A008292.
 * @author Gregory Morse
 */
public class A143505 extends BaseTriangle {
  /** Construct the sequence. */
  public A143505() {
    super(1, 1, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = Math.floorMod(k - n + 1, 2); j < n; j += 2) {
      sum = sum.add(Functions.EULERIAN1.z(n, j).multiply(Binomial.binomial(j, (k - n + 1 + j) / 2)));
    }
    return sum;
  }
}
