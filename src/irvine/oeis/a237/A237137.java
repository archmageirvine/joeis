package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237137 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237137 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237137() {
    super(4, 4, 0, 0, 1, 1);
  }
}
