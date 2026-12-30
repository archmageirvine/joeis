package irvine.oeis.a096;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A096794 Triangle read by rows: a(n,k) = number of Dyck n-paths such that number of DUs at level 1 plus number of UDs at level 2 is k, 0&lt;=k&lt;=n-1.
 * @author Gregory Morse
 */
public class A096794 extends LambdaTable {

  /** Construct the sequence. */
  public A096794() {
    super(1, 1, n -> new Integer[] {0, n - 1}, (n, k) -> {
      final int m = k + 1;
      Z sum = Z.ZERO;
      for (int j = 0; j <= n - m; ++j) {
        final Z term = Binomial.binomial(j + m - 1, j).multiply(j + m).multiply(Binomial.binomial(2 * n - j - m - 1, n - j - m));
        sum = sum.signedAdd((j & 1) == 0, term);
      }
      return sum.shiftLeft(k).divide(n);
    });
  }
}
