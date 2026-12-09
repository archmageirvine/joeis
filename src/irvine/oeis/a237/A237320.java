package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237320 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237320 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237320() {
    super(5, 3, 1, -1, 1, 1);
  }
}
