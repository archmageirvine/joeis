package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097777 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n containing k U H^j Us for some j&gt;0, where U=(1,1) and H=(1,0) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A097777 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097777() {
    super(0, Mode.PEAKLESS, Statistic.UP_AFTER_GAP, 0, 0, null);
  }
}
