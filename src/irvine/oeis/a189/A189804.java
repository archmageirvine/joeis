package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A189804 Triangle read by rows: T(n,k) is the number of compositions of set {1, 2, ..., k} into exactly n blocks, each of size 1, 2 or 3 (n &gt;= 0, 0 &lt;= k &lt;= 3*n).
 * @author Gregory Morse
 */
public class A189804 extends LambdaTable {

  /** Construct the sequence. */
  public A189804() {
    super(0, 0, r -> new Integer[] {0, 3 * r}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(3).multiply(n).subtract(k).longValueExact(),
        j -> new Q(Functions.FACTORIAL.z(k)).divide(new Q(Z.valueOf(2)).pow(Z.valueOf(k).add(j)
        .subtract(Z.valueOf(2).multiply(n)).longValueExact()).multiply(new Q(Z.valueOf(3))
        .pow(Z.valueOf(n).subtract(j).longValueExact()))).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(2).multiply(j).add(k)
        .subtract(Z.valueOf(3).multiply(n)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
