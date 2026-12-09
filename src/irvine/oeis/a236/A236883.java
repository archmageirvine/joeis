package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236883 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236883 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236883() {
    super(8, 3, 0, 1, 1, 1);
  }
}
