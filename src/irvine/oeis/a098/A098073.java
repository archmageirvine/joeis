package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098073 Triangle read by rows: T(n,k) is number of peakless Motzkin paths of length n and having k UHH...HD's starting above level 0, where U=(1,1), H=(1,0) and D=(1,-1) (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098073 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098073() {
    super(0, Mode.PEAKLESS, Statistic.HIGH_HUMP, 0, 0, null);
  }
}
