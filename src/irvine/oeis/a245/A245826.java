package irvine.oeis.a245;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A245826 Triangle read by rows: T(m,n) is the Szeged index of the grid graph P_m X P_n  (1 &lt;= n &lt;= m).
 * @author Gregory Morse
 */
public class A245826 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A245826() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(1, 6).multiply(n).multiply(k).multiply(Z.valueOf(n).square().multiply(2).multiply(Z.valueOf(k)
        .square()).subtract(Z.valueOf(n).square()).subtract(Z.valueOf(k).square()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
