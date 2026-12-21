package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A102480 Triangle read by rows: row n contains the numbers C(n,k)^(k-1) for 0 &lt;= k &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A102480 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A102480() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).pow(Z.valueOf(k)
        .subtract(1).longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
