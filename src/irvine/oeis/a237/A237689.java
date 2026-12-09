package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237689 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237689 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237689() {
    super(3, 4, 1, -1, 1, 1);
  }
}
