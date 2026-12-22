package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174119 Triangle T(n, k) = ((n-k)/6)*binomial(n-1, k-1)*binomial(2*n, 2*k) with T(n, 0) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A174119 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174119() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(k).equals(Z.valueOf(0)) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(n).subtract(k), 6).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(2).multiply(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
