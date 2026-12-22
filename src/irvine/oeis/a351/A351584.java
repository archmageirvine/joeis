package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A351584 Triangle read by rows: T(n,k) = A(k,n-k), 1 &lt;= k &lt; n, 2 &lt;= n, where A(m,n) is the number of distinct strings consisting of one X, 2*m Y's and 2*n Z's in which the X lies to the right of at least m Y's and at least n Z's.
 * @author Gregory Morse
 */
public class A351584 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A351584() {
    super(2, 2, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).subtract(k).multiply(4).multiply(k).add(Z.valueOf(3).multiply(n)).add(2)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(2), Z.valueOf(2).multiply(k).add(1))),
        Z.valueOf(4).multiply(n).add(4)).subtract(new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .pow(2).multiply(n), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
