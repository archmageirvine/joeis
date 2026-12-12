package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114690 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and having k weak ascents (1 &lt;= k &lt;= ceiling(n/2)).
 * @author Gregory Morse
 */
public class A114690 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114690() {
    super(1, Mode.MOTZKIN, Statistic.WEAK_ASCENT, 1, 1, n -> (n + 1) / 2);
  }
}
