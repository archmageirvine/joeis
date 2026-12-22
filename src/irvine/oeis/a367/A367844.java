package irvine.oeis.a367;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A367844 Triangle read by rows: T(n, k) = (n+5)*n/2 + 1 + (n^2 mod 3) - 3*k for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A367844 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A367844() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(5).multiply(n), 2).add(1).add(Z.valueOf(n).pow(2).mod(Z.valueOf(3)))
        .subtract(Z.valueOf(3).multiply(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
