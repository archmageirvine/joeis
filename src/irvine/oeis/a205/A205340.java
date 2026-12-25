package irvine.oeis.a205;

import irvine.oeis.recur.ClosedBoundedStepWalks;

/**
 * A205340 Number of length n+1 nonnegative integer arrays starting and ending with 0 with adjacent elements unequal but differing by no more than 7.
 * @author Gregory Morse
 */
public class A205340 extends ClosedBoundedStepWalks {

  /** Construct the sequence. */
  public A205340() {
    super(7);
  }
}
