package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A319120 T(n, k) = binomial(n - k - 1, k)*binomial(2*n - 2*k, n)/(n + 1), for n &gt;= 1 and 0 &lt;= k &lt;= floor((n - 1)/2), triangle read by rows.
 * @author Gregory Morse
 */
public class A319120 extends LambdaTable {

  /** Construct the sequence. */
  public A319120() {
    super(1, 1, r -> new Integer[] {0, Math.floorDiv(r - 1, 2)}, (n, k) -> {
      final Q value = new Q(1, Z.valueOf(n).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(1),
        Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(Z.valueOf(2)
        .multiply(k)), Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
