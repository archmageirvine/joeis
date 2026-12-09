package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237064 Number of (n+1)X(5+1) 0..2 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237064 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237064() {
    super(6, 3, 1, -1, 1, 1);
  }
}
