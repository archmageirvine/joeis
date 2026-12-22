package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A321697 T(j,k) = binomial(j^k,k)/j, j &lt;= m, k &lt;= j, written as triangle T(j,k).
 * @author Gregory Morse
 */
public class A321697 extends LambdaTable {

  /** Construct the sequence. */
  public A321697() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).pow(k), Z.valueOf(k)), n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
