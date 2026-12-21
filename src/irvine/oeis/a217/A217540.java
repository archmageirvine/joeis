package irvine.oeis.a217;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A217540 Scambler statistic on Dyck paths. Triangle T(n, k) read by rows, n &gt;= 0, -n &lt;= k &lt;= n, T(n, k) is the number of Dyck paths of semilength n and k = number of returns + number of hills - number of peaks.
 * @author Gregory Morse
 */
public class A217540 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A217540() {
    super(0, 0, 1, n -> 2 * n, (x, y, r, s) -> {
      // Shift by n: n minus the number of peaks counts consecutive pairs UU.
      if (s > 0) {
        return r > 0 ? 1 : 0;
      }
      return y == 1 ? (r > 0 ? 2 : 1) : 0;
    });
  }
}
