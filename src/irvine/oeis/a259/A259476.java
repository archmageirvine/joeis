package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A259476 Cayley's triangle of V numbers; triangle V(n,k), n &gt;= 4, n &lt;= k &lt;= 2*n-4, read by rows.
 * @author Gregory Morse
 */
public class A259476 extends LambdaTable {

  /** Construct the sequence. */
  public A259476() {
    super(4, 4, r -> new Integer[] {r, 2 * r - 4}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(n)).multiply(2)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(n).add(2))),
        Z.valueOf(n).subtract(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
