package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237382 Number of (n+1)X(6+1) 0..2 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237382 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237382() {
    super(7, 3, 1, -1, -1, 1);
  }
}
