package irvine.oeis.a110;

import irvine.oeis.triangle.PeaklessMotzkinTriangle;

/**
 * A110238 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= ceiling(n/2)-2) is the number of (1,1) steps starting at level k in all peakless Motzkin paths of length n (can be easily translated into RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A110238 extends PeaklessMotzkinTriangle {

  /** Construct the sequence. */
  public A110238() {
    super(3, Statistic.UP);
  }
}
