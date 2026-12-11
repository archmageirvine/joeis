package irvine.oeis.a104;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A104549 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k horizontal segments (a horizontal segment is a maximal string of horizontal steps).
 * @author Gregory Morse
 */
public class A104549 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A104549() {
    super(0, Mode.SCHROEDER, Statistic.FLAT_RUN, 0, 0, n -> (2 * n + 1) / 3);
  }
}
