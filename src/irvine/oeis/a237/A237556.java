package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237556 Number of (n+1)X(7+1) 0..2 arrays with the maximum minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237556 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237556() {
    super(8, 3, 0, 0, -1, 1);
  }
}
