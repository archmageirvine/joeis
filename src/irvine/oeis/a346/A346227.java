package irvine.oeis.a346;

import irvine.oeis.base.DiagonalIncrementWalks;

/**
 * A346227 Number of n-step 6-dimensional nonnegative lattice walks starting at the origin and using steps that increment all components or decrement one component by 1.
 * @author Gregory Morse
 */
public class A346227 extends DiagonalIncrementWalks {

  /** Construct the sequence. */
  public A346227() {
    super(6);
  }
}
