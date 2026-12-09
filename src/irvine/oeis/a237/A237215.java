package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237215 Number of (n+1)X(4+1) 0..3 arrays with the maximum plus the upper median minus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237215 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237215() {
    super(5, 4, -1, -1, 1, 1);
  }
}
