package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237085 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237085 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237085() {
    super(4, 4, -1, 1, 1, 1);
  }
}
