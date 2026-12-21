package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A337617 T(n, k) = (n + 1)*2^(n + k)*hypergeom([-n, k - n + 1], [2], 1/2), triangle read by rows for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A337617 extends LambdaTable {

  /** Construct the sequence. */
  public A337617() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Z.ONE.shiftLeft(n).multiply(Z.valueOf(2).pow(Z.valueOf(n)
        .add(1)).subtract(1))) : new Q(Z.valueOf(2).pow(Z.valueOf(2).multiply(k).add(1)))
        .multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> new Q(Z.NEG_ONE.pow(j)).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k)
        .subtract(j).longValueExact())).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(j).subtract(k), Z.valueOf(n)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
