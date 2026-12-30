package irvine.oeis.a212;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A212382 Number A(n,k) of Dyck n-paths all of whose ascents have lengths equal to 1+k*m (m&gt;=0); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A212382 extends LambdaTable {

  /** Construct the sequence. */
  public A212382() {
    super(0, 0, d -> new Integer[] {0, d}, (d, n) -> {
      final int k = d - n;
      if (k == 0 || n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int b = n; b > 0; b -= k) {
        sum = sum.add(Binomial.binomial(n + 1, b).multiply(Binomial.binomial((n - b) / k + b - 1, b - 1)));
      }
      return sum.divide(n + 1);
    });
  }
}
