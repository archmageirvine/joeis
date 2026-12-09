package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237543 Number of (n+1)X(5+1) 0..3 arrays with the maximum plus the lower median minus the upper median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237543 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237543() {
    super(6, 4, -1, 1, -1, 1);
  }
}
