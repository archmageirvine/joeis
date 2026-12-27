package irvine.oeis.a346;

import irvine.oeis.base.DiagonalIncrementWalks;

/**
 * A346228 Number of n-step 7-dimensional nonnegative lattice walks starting at the origin and using steps that increment all components or decrement one component by 1.
 * @author Gregory Morse
 */
public class A346228 extends DiagonalIncrementWalks {

  /** Construct the sequence. */
  public A346228() {
    super(7);
  }
}
