package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107504 Theta series of quadratic form with Gram matrix [ 12, -1, 5, 2; -1, 12, 5, 2; 5, 5, 14, 3; 2, 2, 3, 22].
 * @author Gregory Morse
 */
public class A107504 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107504() {
    super(new long[][] {
      {12, -1, 5, 2},
      {-1, 12, 5, 2},
      {5, 5, 14, 3},
      {2, 2, 3, 22}
    }, 2);
  }
}
