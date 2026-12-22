package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A137943 Triangle read by rows: T(n, k) is the coefficient of x^k in P_n(x) for n &gt;= 0 and 0 &lt;= k &lt;= n, where Sum_{n&gt;=0} P_n(x)*t^n/n! = exp(x*t) / (2*t^3 + 3*t^2 - 1).
 * @author Gregory Morse
 */
public class A137943 extends LambdaTable {

  /** Construct the sequence. */
  public A137943() {
    super(1, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(k)).negate().multiply(new Q(Z.valueOf(2))
        .pow(Z.valueOf(n).subtract(k).add(2).longValueExact()).add(Z.NEG_ONE.pow(Z.valueOf(n)
        .subtract(k)).multiply(Z.valueOf(n).subtract(k).multiply(3).add(5)))).divide(9);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
