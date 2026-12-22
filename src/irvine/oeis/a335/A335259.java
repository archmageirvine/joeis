package irvine.oeis.a335;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A335259 Triangle read by rows: T(n,k) = k^ceiling(n/k) for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A335259 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A335259() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k)).pow(new Q(n, k).ceiling().longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
