package irvine.oeis.a346;

import irvine.oeis.base.DiagonalIncrementWalks;

/**
 * A346230 Number of n-step 9-dimensional nonnegative lattice walks starting at the origin and using steps that increment all components or decrement one component by 1.
 * @author Gregory Morse
 */
public class A346230 extends DiagonalIncrementWalks {

  /** Construct the sequence. */
  public A346230() {
    super(9);
  }
}
