package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237223 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237223 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237223() {
    super(6, 4, 0, 1, -1, 1);
  }
}
