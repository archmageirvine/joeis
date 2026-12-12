package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101920 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k up steps starting at an odd height.
 * @author Gregory Morse
 */
public class A101920 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101920() {
    super(1, Mode.SCHROEDER, Statistic.ODD_UP, 1, 0, n -> n - 1);
  }
}
