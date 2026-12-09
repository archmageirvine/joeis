package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237323 Number of (n+1)X(7+1) 0..2 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237323 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237323() {
    super(8, 3, 1, -1, 1, 1);
  }
}
