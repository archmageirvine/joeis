package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236889 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the upper median minus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236889 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236889() {
    super(5, 3, -1, -1, 1, 1);
  }
}
