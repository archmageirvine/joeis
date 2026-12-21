package irvine.oeis.a097;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A097608 Triangle read by rows: number of Dyck paths of semilength n and having abscissa of the leftmost valley equal to k (if no valley, then it is taken to be 2n; 2&lt;=k&lt;=2n).
 * @author Gregory Morse
 */
public class A097608 extends LambdaTable {

  /** Construct the sequence. */
  public A097608() {
    super(1, 1, n -> new Integer[] {2, 2 * n}, (n, k) -> {
      if (k == 2 * n) {
        return Z.ONE;
      }
      // First ascent of length a, followed by k-a down steps and one up step.
      Z sum = Z.ZERO;
      for (int a = (k + 1) / 2; a <= Math.min(k - 1, n - 1); ++a) {
        final int m = n - a - 1;
        final int h = 2 * a - k + 1;
        sum = sum.add(Binomial.binomial(2 * m + h, m).multiply(h + 1).divide(m + h + 1));
      }
      return sum;
    });
  }
}
