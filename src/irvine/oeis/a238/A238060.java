package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238060 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238060 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238060() {
    super(4, 4, 0, 1, -1, 1);
  }
}
