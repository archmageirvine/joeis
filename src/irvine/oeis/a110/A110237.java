package irvine.oeis.a110;

import irvine.oeis.triangle.PeaklessMotzkinTriangle;

/**
 * A110237 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= ceiling(n/2)-1) is the number of (1,0) steps at level k in all peakless Motzkin paths of length n (can be easily translated into RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A110237 extends PeaklessMotzkinTriangle {

  /** Construct the sequence. */
  public A110237() {
    super(1, Statistic.LEVEL);
  }
}
