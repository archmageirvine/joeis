package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A299504 Triangle read by rows, T(n,k) = (k+1)^(n-k)*k! for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A299504 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A299504() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).add(1)).pow(Z.valueOf(n).subtract(k).longValueExact())
        .multiply(Functions.FACTORIAL.z(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
