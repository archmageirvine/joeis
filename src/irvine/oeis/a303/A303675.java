package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A303675 Triangle read by rows: coefficients in the sum of odd powers as expressed by Faulhaber's theorem, T(n, k) for n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A303675 extends LambdaTable {

  /** Construct the sequence. */
  public A303675() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = new Q(1, Z.valueOf(n).subtract(k).add(1)).multiply(Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).add(1).longValueExact(), j -> Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(1).multiply(2), Z.valueOf(j)))
        .multiply(Z.valueOf(n).subtract(k).add(1).subtract(j).pow(Z.valueOf(2).multiply(n)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
