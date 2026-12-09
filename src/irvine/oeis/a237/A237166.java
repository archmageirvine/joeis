package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237166 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237166 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237166() {
    super(8, 3, 1, -1, -1, 1);
  }
}
