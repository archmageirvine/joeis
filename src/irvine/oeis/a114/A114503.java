package irvine.oeis.a114;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A114503 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n for which height of first peak + height of last peak = k (n&gt;=1; 2&lt;=k&lt;=2n).
 * @author Gregory Morse
 */
public class A114503 extends LambdaTable {

  /** Construct the sequence. */
  public A114503() {
    super(1, 1, n -> new Integer[] {2, 2 * n}, (n, k) -> {
      Z sum = k == 2 * n ? Z.ONE : Z.ZERO;
      for (int j = Math.max(0, k - n); 2 * j <= k - 2; ++j) {
        final long r = k - 2L * j - 1;
        final long m = n - k + j;
        sum = sum.add(Binomial.binomial(2 * m + r, m).multiply(r).multiply(r).divide(2 * m + r));
      }
      return sum;
    });
  }
}
