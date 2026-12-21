package irvine.oeis.a192;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A192020 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the binomial tree of order n (1 &lt;= k &lt;= 2n-1; entries in row n are the coefficients of the corresponding Wiener polynomial).
 * @author Gregory Morse
 */
public class A192020 extends LambdaTable {

  /** Construct the sequence. */
  public A192020() {
    super(0, 1, n -> new Integer[] {1, 2 * n - 1}, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j < n; ++j) {
        sum = sum.multiply2().add(Binomial.binomial(2 * j, k - 1));
      }
      return sum;
    });
  }
}
