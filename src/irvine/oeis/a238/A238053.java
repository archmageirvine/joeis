package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238053 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238053 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238053() {
    super(6, 4, 1, -1, -1, 1);
  }
}
