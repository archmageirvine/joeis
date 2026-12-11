package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101919 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k up steps starting at even heights.
 * @author Gregory Morse
 */
public class A101919 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101919() {
    super(0, Mode.SCHROEDER, Statistic.EVEN_UP, 0, 0, n -> n);
  }
}
