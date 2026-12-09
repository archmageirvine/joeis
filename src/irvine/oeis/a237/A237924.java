package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237924 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237924 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237924() {
    super(4, 4, 0, 1, 0, 1);
  }
}
