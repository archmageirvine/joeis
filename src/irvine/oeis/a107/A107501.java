package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107501 Theta series of quadratic form with Gram matrix [ 6, 3, 2, 2; 3, 8, 1, 1; 2, 1, 18, 5; 2, 1, 5, 44].
 * @author Gregory Morse
 */
public class A107501 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107501() {
    super(new long[][] {
      {6, 3, 2, 2},
      {3, 8, 1, 1},
      {2, 1, 18, 5},
      {2, 1, 5, 44}
    }, 2);
  }
}
