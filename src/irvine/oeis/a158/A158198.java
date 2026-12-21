package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A158198 Triangle T(n, k) = Sum_{j=0..k-1} (-1)^j*binomial(k, j+1)*(k-j)^(n-k), read by rows.
 * @author Gregory Morse
 */
public class A158198 extends LambdaTable {

  /** Construct the sequence. */
  public A158198() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), i -> new Q(Z.NEG_ONE.pow(i)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i).add(1)))).multiply(new Q(Z.valueOf(k)
        .subtract(i)).pow(Z.valueOf(n).subtract(k).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
