package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101894 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k peaks at odd height.
 * @author Gregory Morse
 */
public class A101894 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101894() {
    super(0, Mode.SCHROEDER, Statistic.ODD_PEAK, 0, 0, n -> n);
  }
}
