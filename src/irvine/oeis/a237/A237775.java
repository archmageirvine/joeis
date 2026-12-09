package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237775 Number of (n+1)X(4+1) 0..2 arrays with the maximum plus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237775 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237775() {
    super(5, 3, 0, 0, 1, 1);
  }
}
