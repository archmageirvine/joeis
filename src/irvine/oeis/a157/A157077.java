package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A157077 Triangle read by rows, coefficients of the Legendre polynomials P(n, x) times 2^n: T(n, k) = 2^n * [x^k] P(n, x), n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A157077 extends LambdaTable {

  /** Construct the sequence. */
  public A157077() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(new Q(Z.valueOf(n).subtract(k), 2).floor())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), new Q(Z.valueOf(n).subtract(k), 2).floor()))
        .multiply(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).add(1)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
