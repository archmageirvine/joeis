package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237486 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237486 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237486() {
    super(6, 4, 1, -1, 0, 1);
  }
}
