package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114711 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n and having k weak ascents (1 &lt;= k &lt;= ceiling(n/3)).
 * @author Gregory Morse
 */
public class A114711 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114711() {
    super(1, Mode.PEAKLESS, Statistic.WEAK_ASCENT, 1, 1, n -> (n + 2) / 3);
  }
}
