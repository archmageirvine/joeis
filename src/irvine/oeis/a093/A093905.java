package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A093905 Triangle read by rows: for 0 &lt;= k &lt; n, a(n, k) is the sum of the products of all subsets of {n-k, n-k+1, ..., n} with k members.
 * @author Gregory Morse
 */
public class A093905 extends LambdaTable {

  /** Construct the sequence. */
  public A093905() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.product(Z.valueOf(n).subtract(k).longValueExact(), n, i -> Z.valueOf(i)))
        .multiply(Rationals.SINGLETON.sum(Z.valueOf(n).subtract(k).longValueExact(), n, i -> new Q(1,
        i)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
