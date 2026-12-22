package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A348685 Triangle read by rows, T(n, k) = 2^(2*n - HammingWeight(k)), for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A348685 extends LambdaTable {

  /** Construct the sequence. */
  public A348685() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).pow(Z.valueOf(2).multiply(n)
        .subtract(Z.valueOf(k).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).longValueExact());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
