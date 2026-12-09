package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236824 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236824 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236824() {
    super(5, 3, 1, -1, 0, 1);
  }
}
