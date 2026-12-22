package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350528 Triangle read by rows: T(n,k) is the number of labeled quasi-threshold graphs on vertex set [n] with k components, for n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A350528 extends LambdaTable {

  /** Construct the sequence. */
  public A350528() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(1, n, j -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(j))
        .multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j))).multiply(k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k)))).multiply(new Q(Z.valueOf(j))
        .pow(Z.valueOf(j).subtract(k).subtract(1).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
