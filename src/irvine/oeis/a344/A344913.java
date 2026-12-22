package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A344913 Table read by rows, T(n, k) (for 0 &lt;= k &lt;= n) = (-2)^(n - k)*k!*Stirling2(n, k).
 * @author Gregory Morse
 */
public class A344913 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A344913() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(-2)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .multiply(Functions.FACTORIAL.z(k)).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
