package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237163 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237163 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237163() {
    super(5, 3, 1, -1, -1, 1);
  }
}
