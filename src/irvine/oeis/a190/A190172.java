package irvine.oeis.a190;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A190172 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n having k UHD's; here U=(1,1), H=(1,0), and D=(1,-1).
 * @author Gregory Morse
 */
public class A190172 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A190172() {
    super(0, Mode.PEAKLESS, Statistic.UHD, 0, 0, n -> n / 3);
  }
}
