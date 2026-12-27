package irvine.oeis.a346;

import irvine.oeis.base.DiagonalIncrementWalks;

/**
 * A346231 Number of n-step 10-dimensional nonnegative lattice walks starting at the origin and using steps that increment all components or decrement one component by 1.
 * @author Gregory Morse
 */
public class A346231 extends DiagonalIncrementWalks {

  /** Construct the sequence. */
  public A346231() {
    super(10);
  }
}
