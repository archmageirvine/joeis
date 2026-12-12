package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098083 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n containing k DHH...HU's, where U=(1,1), D=(1,-1) and H=(1,0) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098083 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098083() {
    super(0, Mode.PEAKLESS, Statistic.VALLEY_AFTER_GAP, 0, 0, n -> Math.max(0, (n - 3) / 4));
  }
}
