package irvine.oeis.a123;

import irvine.oeis.EllipsoidThetaSeries;

/**
 * A123067 Theta series of the "Little Methuselah" quadratic form x^2 + 2*y^2 + y*z + 4*z^2.
 * @author Gregory Morse
 */
public class A123067 extends EllipsoidThetaSeries {

  /** Construct the sequence. */
  public A123067() {
    super(new long[][] {
      {2, 0, 0},
      {0, 4, 1},
      {0, 1, 8}
    }, 2);
  }
}
