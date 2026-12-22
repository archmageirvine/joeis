package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A102479 Triangle read by rows: row n contains the numbers C(n,k)^(k-1) for 0 &lt;= k &lt;= n-1, n &gt;= 1.
 * @author Gregory Morse
 */
public class A102479 extends LambdaTable {

  /** Construct the sequence. */
  public A102479() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).pow(Z.valueOf(k)
        .subtract(1).longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
