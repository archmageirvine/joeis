package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107502 Theta series of quadratic form with Gram matrix [ 4, 1, 0, -1; 1, 10, 0, 3; 0, 0, 26, 13; -1, 3, 13, 36].
 * @author Gregory Morse
 */
public class A107502 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107502() {
    super(new long[][] {
      {4, 1, 0, -1},
      {1, 10, 0, 3},
      {0, 0, 26, 13},
      {-1, 3, 13, 36}
    }, 2);
  }
}
