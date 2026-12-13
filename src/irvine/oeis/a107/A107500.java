package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107500 Theta series of quadratic form with Gram matrix [ 10, 4, 4, 1; 4, 12, -1, 3; 4, -1, 12, 3; 1, 3, 3, 30].
 * @author Gregory Morse
 */
public class A107500 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107500() {
    super(new long[][] {
      {10, 4, 4, 1},
      {4, 12, -1, 3},
      {4, -1, 12, 3},
      {1, 3, 3, 30}
    }, 2);
  }
}
