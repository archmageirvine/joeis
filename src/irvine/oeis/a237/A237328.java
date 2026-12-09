package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237328 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237328 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237328() {
    super(5, 3, -1, 1, 1, 1);
  }
}
