package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237098 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237098 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237098() {
    super(8, 3, 0, 1, -1, 1);
  }
}
