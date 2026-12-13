package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107499 Theta series of quadratic form with Gram matrix [ 6, 2, 2, 1; 2, 18, 5, 9; 2, 5, 18, 9; 1, 9, 9, 24].
 * @author Gregory Morse
 */
public class A107499 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107499() {
    super(new long[][] {
      {6, 2, 2, 1},
      {2, 18, 5, 9},
      {2, 5, 18, 9},
      {1, 9, 9, 24}
    }, 2);
  }
}
