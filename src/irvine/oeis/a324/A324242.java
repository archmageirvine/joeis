package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A324242 Incomplete Lucas numbers: irregular triangular array L(n,k) = Sum_{j = 0..k} (n/(n-j)) * binomial(n-j, j), read by rows, with n &gt;= 1 and 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A324242 extends LambdaTable {

  /** Construct the sequence. */
  public A324242() {
    super(1, 1, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, k, j -> new Q(n, Z.valueOf(n).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(j), Z.valueOf(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
