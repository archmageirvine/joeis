package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237141 Number of (n+1)X(7+1) 0..3 arrays with the maximum plus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237141 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237141() {
    super(8, 4, 0, 0, 1, 1);
  }
}
