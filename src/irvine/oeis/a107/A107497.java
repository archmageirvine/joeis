package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107497 Theta series of quadratic form with Gram matrix [ 2, 1, 1, 1; 1, 20, 7, 7; 1, 7, 20, 7; 1, 7, 7, 46].
 * @author Gregory Morse
 */
public class A107497 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107497() {
    super(new long[][] {
      {2, 1, 1, 1},
      {1, 20, 7, 7},
      {1, 7, 20, 7},
      {1, 7, 7, 46}
    }, 2);
  }
}
