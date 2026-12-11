package irvine.oeis.a190;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A190170 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n and having k UHD's starting at level 0; here U=(1,1), H=(1,0), and D=(1,-1).
 * @author Gregory Morse
 */
public class A190170 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A190170() {
    super(0, Mode.PEAKLESS, Statistic.BASE_UHD, 0, 0, n -> n / 3);
  }
}
