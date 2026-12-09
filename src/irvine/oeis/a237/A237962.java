package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237962 Number of (n+1)X(5+1) 0..2 arrays with the maximum plus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237962 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237962() {
    super(6, 3, -1, 1, 0, 1);
  }
}
