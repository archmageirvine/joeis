package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A123588 Triangle read by rows: T(n, k) is the coefficient of x^k in the polynomial 1 - ChT(n, x^(1/2))^2, where ChT(n, x) is the n-th Chebyshev polynomial of the first kind, evaluated at x (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A123588 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A123588() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(n).mod(Z.valueOf(2))) : new Q(Z.NEG_ONE
        .pow(Z.valueOf(n).add(k).subtract(1))).multiply(new Q(Z.valueOf(4)).pow(Z.valueOf(k)
        .subtract(1).longValueExact())).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(2)
        .multiply(k)).multiply(2).subtract(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1),
        Z.valueOf(2).multiply(k).subtract(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
