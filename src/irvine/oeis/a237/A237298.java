package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237298 Number of (n+1)X(6+1) 0..3 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237298 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237298() {
    super(7, 4, 1, -1, -1, 1);
  }
}
