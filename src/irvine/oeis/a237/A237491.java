package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237491 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the upper median minus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237491 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237491() {
    super(4, 4, -1, -1, 1, 1);
  }
}
