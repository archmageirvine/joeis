package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A202409 Triangle read by rows, n&gt;=1, 1&lt;=k&lt;=n, T(n,k) = k*binomial(n,k)^3*(n^2+n-k*n-k+k^2)/((n-k+1)^2*n).
 * @author Gregory Morse
 */
public class A202409 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A202409() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).pow(3).multiply(k).multiply(Z.valueOf(n)
        .square().add(n).subtract(Z.valueOf(k).multiply(n)).subtract(k).add(Z.valueOf(k).square())),
        Z.valueOf(n).subtract(k).add(1).square().multiply(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
