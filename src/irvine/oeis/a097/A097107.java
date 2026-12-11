package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097107 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n and containing a total of k level steps H in all DHH...HU's, where U=(1,1), H=(1,0) and D=(1,-1) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A097107 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097107() {
    super(0, Mode.PEAKLESS, Statistic.VALLEY_GAP_SIZE, 0, 0, null);
  }
}
