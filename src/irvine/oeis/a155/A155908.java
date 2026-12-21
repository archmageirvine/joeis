package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A155908 Triangle T(n, k) = f(n, k) + f(n, n-k) where T(0, 0) = 1 and f(n, k) = 1/(n+1)*Sum_{j=0..k+1} (-1)^(k-j+1)* binomial(n+1, j)*j^n, read by rows.
 * @author Gregory Morse
 */
public class A155908 extends LambdaTable {

  /** Construct the sequence. */
  public A155908() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Integers.SINGLETON.sum(0,
        Z.valueOf(k).add(1).longValueExact(), j -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(j).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))).multiply(Z.valueOf(j).pow(n))),
        Z.valueOf(n).add(1)).add(new Q(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k)
        .add(1).longValueExact(), j -> Z.NEG_ONE.pow(Z.valueOf(n).subtract(k).subtract(j).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))).multiply(Z.valueOf(j).pow(n))),
        Z.valueOf(n).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
