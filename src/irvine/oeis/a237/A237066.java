package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237066 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237066 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237066() {
    super(8, 3, 1, -1, 1, 1);
  }
}
