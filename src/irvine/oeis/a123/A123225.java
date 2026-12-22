package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A123225 Triangle read by rows: T(n,d) = (n!/d!)*(n+1)*binomial(2n-d+1,n+1)/(n-d+1) (0 &lt;= d &lt;= n).
 * @author Gregory Morse
 */
public class A123225 extends LambdaTable {

  /** Construct the sequence. */
  public A123225() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(k)).multiply(Z.valueOf(n).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k).add(1), Z.valueOf(n).add(1)))
        .divide(Z.valueOf(n).subtract(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
