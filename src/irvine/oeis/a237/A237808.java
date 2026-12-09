package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237808 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the upper median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237808 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237808() {
    super(8, 3, -1, 0, 1, 1);
  }
}
