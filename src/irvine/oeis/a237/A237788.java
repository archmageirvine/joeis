package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237788 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237788 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237788() {
    super(4, 4, 1, -1, 0, 1);
  }
}
