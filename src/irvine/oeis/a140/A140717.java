package irvine.oeis.a140;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A140717 Triangle read by rows: T(n,k) is the number of Dyck paths d of semilength n such that sum of peakheights of d - number of peaks of d = k (n &gt;= 0, 0 &lt;= k &lt;= floor(n^2/4)).
 * @author Gregory Morse
 */
public class A140717 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A140717() {
    super(0, 0, 1, n -> n * n / 4, (x, y, r, s) -> r > 0 && s < 0 ? y - 1 : 0);
  }
}
