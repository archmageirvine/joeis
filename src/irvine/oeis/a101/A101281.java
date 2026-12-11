package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101281 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k low humps.
 * @author Gregory Morse
 */
public class A101281 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101281() {
    super(0, Mode.SCHROEDER, Statistic.BASE_HUMP, 0, 0, n -> n);
  }
}
