package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237165 Number of (n+1)X(6+1) 0..2 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237165 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237165() {
    super(7, 3, 1, -1, -1, 1);
  }
}
