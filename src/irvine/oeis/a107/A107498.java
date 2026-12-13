package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107498 Theta series of quadratic form with Gram matrix [ 4, -1, 1, 1; -1, 10, 3, 3; 1, 3, 10, -3; 1, 3, -3, 88].
 * @author Gregory Morse
 */
public class A107498 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107498() {
    super(new long[][] {
      {4, -1, 1, 1},
      {-1, 10, 3, 3},
      {1, 3, 10, -3},
      {1, 3, -3, 88}
    }, 2);
  }
}
