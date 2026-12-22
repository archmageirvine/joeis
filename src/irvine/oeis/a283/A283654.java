package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A283654 Triangle T(n,m) read by rows: number of n X m binary matrices with no rows or columns in which all entries are the same (n &gt;= 1, 1 &lt;= m &lt;= n).
 * @author Gregory Morse
 */
public class A283654 extends LambdaTable {

  /** Construct the sequence. */
  public A283654() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).multiply(Rationals.SINGLETON.sum(0, k, j -> new Q(Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)))).multiply(new Q(Z.valueOf(2))
        .pow(Z.valueOf(k).subtract(j).longValueExact()).subtract(1).pow(n)))).add(Z.valueOf(2)
        .pow(Z.valueOf(n).multiply(k))).add(Z.ONE.shiftLeft(n).subtract(2).pow(k)).add(Z.ONE.shiftLeft(k)
        .subtract(2).pow(n)).subtract(Z.ONE.shiftLeft(k).subtract(1).pow(n).multiply(2))
        .subtract(Z.ONE.shiftLeft(n).subtract(1).pow(k).multiply(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
