package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098050 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n and containing a total of k level steps H in all UHH...HD's, where U=(1,1), H=(1,0) and D=(1,-1) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098050 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098050() {
    super(0, Mode.PEAKLESS, Statistic.HUMP_GAP_SIZE, 0, 0, null);
  }
}
