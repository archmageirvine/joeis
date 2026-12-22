package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A350212 Number T(n,k) of endofunctions on [n] with exactly k isolated fixed points; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A350212 extends LambdaTable {

  /** Construct the sequence. */
  public A350212() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, n, j -> new Q(Z.NEG_ONE.pow(Z.valueOf(j).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))).multiply(new Q(Z.valueOf(n)
        .subtract(j)).pow(Z.valueOf(n).subtract(j).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
