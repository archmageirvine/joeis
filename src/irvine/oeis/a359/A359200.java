package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A359200 Triangle read by rows: T(n, k) = A358125(n,k)*binomial(n-1, k), 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A359200 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A359200() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Z.ONE.shiftLeft(n)).subtract(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k)
        .subtract(1).longValueExact())).subtract(Z.ONE.shiftLeft(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
