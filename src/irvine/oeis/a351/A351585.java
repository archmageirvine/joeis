package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A351585 Triangle read by rows: T(n,k) = A(k,n-k), 1 &lt;= k &lt; n, 2 &lt;= n, where A(m,n) is the number of distinct strings consisting of one X, m+n-1 Y's and m+n-1 Z's in which the X lies to the right of at least m Y's and at least m Z's.
 * @author Gregory Morse
 */
public class A351585 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A351585() {
    super(2, 2, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).subtract(k).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(1),
        Z.valueOf(n)))).subtract(new Q(Z.valueOf(2).multiply(k).multiply(Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(k).subtract(1), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(Z.valueOf(2).multiply(k))
        .subtract(1), Z.valueOf(n).subtract(k))), n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
