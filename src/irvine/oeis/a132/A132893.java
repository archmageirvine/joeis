package irvine.oeis.a132;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A132893 Triangle read by rows: T(n,k) is the number of paths of length n with steps U=(1,1), D=(1,-1) and H=(1,0), starting at (0,0), staying weakly above the x-axis (i.e., left factors of Motzkin paths) and having k peaks (i.e., UDs), 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A132893 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A132893() {
    super(0, Mode.PREFIX, Statistic.PEAK, 0, 0, n -> n / 2);
  }
}
