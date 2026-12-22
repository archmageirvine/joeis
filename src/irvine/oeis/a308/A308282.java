package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A308282 The fifth power of the unsigned Lah triangular matrix A105278.
 * @author Gregory Morse
 */
public class A308282 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A308282() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(5)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)))
        .multiply(Functions.FACTORIAL.z(n)).divide(Functions.FACTORIAL.z(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
