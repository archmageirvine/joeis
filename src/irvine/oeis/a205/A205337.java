package irvine.oeis.a205;

import irvine.oeis.recur.ClosedBoundedStepWalks;

/**
 * A205337 Number of length n+1 nonnegative integer arrays starting and ending with 0 with adjacent elements unequal but differing by no more than 4.
 * @author Gregory Morse
 */
public class A205337 extends ClosedBoundedStepWalks {

  /** Construct the sequence. */
  public A205337() {
    super(4);
  }
}
