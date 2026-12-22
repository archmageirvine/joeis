package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A330798 Triangle read by rows, interpolating between the central binomial coefficients and the central coefficients of the Catalan triangle. T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A330798 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A330798() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(1), Z.valueOf(n).add(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(k), Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
