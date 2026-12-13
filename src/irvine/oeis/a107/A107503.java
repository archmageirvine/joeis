package irvine.oeis.a107;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A107503 Theta series of quadratic form with Gram matrix [ 8, 1, 1, -1; 1, 18, 5, 8; 1, 5, 18, 8; -1, 8, 8, 18].
 * @author Gregory Morse
 */
public class A107503 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A107503() {
    super(new long[][] {
      {8, 1, 1, -1},
      {1, 18, 5, 8},
      {1, 5, 18, 8},
      {-1, 8, 8, 18}
    }, 2);
  }
}
