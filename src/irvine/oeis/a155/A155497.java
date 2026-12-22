package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155497 Triangle T(n, k) = binomial(n, k)*binomial(n+1, k+1)*binomial(2*n, 2*k)/(n-k+1), read by rows.
 * @author Gregory Morse
 */
public class A155497 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155497() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .add(1), Z.valueOf(k).add(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n),
        Z.valueOf(2).multiply(k))), Z.valueOf(n).subtract(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
