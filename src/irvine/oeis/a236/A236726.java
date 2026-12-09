package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236726 Number of (n+1)X(6+1) 0..2 arrays with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236726 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236726() {
    super(7, 3, -1, 1, 1, 1);
  }
}
