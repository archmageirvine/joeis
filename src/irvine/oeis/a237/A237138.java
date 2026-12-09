package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237138 Number of (n+1)X(4+1) 0..3 arrays with the maximum plus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237138 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237138() {
    super(5, 4, 0, 0, 1, 1);
  }
}
