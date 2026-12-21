package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A281000 Triangle read by rows: T(n,k) = binomial(2*n+1, 2*k+1)*binomial(2*n-2*k, n-k)/(n+1-k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A281000 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A281000() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(1), Z.valueOf(2).multiply(k).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(Z.valueOf(2).multiply(k)),
        Z.valueOf(n).subtract(k))), Z.valueOf(n).add(1).subtract(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
