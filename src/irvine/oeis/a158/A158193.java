package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A158193 Irregular triangle T(n, k) = ((-1)^(k+1)/2)*Sum_{j=0..n-2*k} binomial(n+2, j)*binomial(n+2, j+k+1)* binomial(n+2, j+2*k+2), read by rows.
 * @author Gregory Morse
 */
public class A158193 extends LambdaTable {

  /** Construct the sequence. */
  public A158193() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(Z.valueOf(2).multiply(k)).longValueExact(),
        j -> Z.NEG_ONE.pow(Z.valueOf(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(j).add(k).add(1)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(2), Z.valueOf(2).multiply(k).add(j).add(2)))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
