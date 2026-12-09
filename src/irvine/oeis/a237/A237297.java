package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237297 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237297 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237297() {
    super(6, 4, 1, -1, -1, 1);
  }
}
