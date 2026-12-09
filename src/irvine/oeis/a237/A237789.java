package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237789 Number of (n+1)X(4+1) 0..3 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237789 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237789() {
    super(5, 4, 1, -1, 0, 1);
  }
}
