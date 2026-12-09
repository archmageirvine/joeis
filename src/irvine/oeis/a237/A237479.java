package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237479 Number of (n+1)X(6+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237479 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237479() {
    super(7, 3, 0, 1, 0, 1);
  }
}
