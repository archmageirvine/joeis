package irvine.oeis.a236;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A236974 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the upper median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236974 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A236974() {
    super(3, 4, -1, 0, 1, 1);
  }
}
