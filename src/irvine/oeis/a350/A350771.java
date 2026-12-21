package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350771 Triangle read by rows: T(n, k) = (2^(n-k-1) + 2^k - 2)*binomial(n-1, k), 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A350771 extends LambdaTable {

  /** Construct the sequence. */
  public A350771() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).subtract(1).longValueExact())
        .add(Z.ONE.shiftLeft(k)).subtract(2).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1),
        Z.valueOf(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
