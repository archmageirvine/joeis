package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A338131 Triangle read by rows, T(n, k) = k^(n - k) + Sum_{i = 1..n-k} k^(n - k - i)*2^(i - 1), for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A338131 extends LambdaTable {

  /** Construct the sequence. */
  public A338131() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(k).longValueExact()).add(Rationals.SINGLETON.sum(1,
        Z.valueOf(n).subtract(k).longValueExact(), i -> new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(k)
        .subtract(i).longValueExact()).multiply(Z.valueOf(2).pow(Z.valueOf(i).subtract(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
