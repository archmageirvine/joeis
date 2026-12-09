package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236814 Number of (n+1)X(3+1) 0..2 arrays with the maximum plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236814 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236814() {
    super(4, 3, -1, 1, 0, 1);
  }
}
