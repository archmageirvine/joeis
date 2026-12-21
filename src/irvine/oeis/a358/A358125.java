package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A358125 Triangle read by rows: T(n, k) = 2^n - 2^(n-k-1) - 2^k, 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A358125 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A358125() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Z.ONE.shiftLeft(n)).subtract(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k)
        .subtract(1).longValueExact())).subtract(Z.ONE.shiftLeft(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
