package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237971 Number of (n+1)X(5+1) 0..3 arrays with the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237971 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237971() {
    super(6, 4, 0, 0, 1, 0);
  }
}
