package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238297 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238297 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238297() {
    super(6, 4, 0, -1, 1, 1);
  }
}
