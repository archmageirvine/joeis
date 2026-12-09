package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237972 Number of (n+1)X(6+1) 0..3 arrays with the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237972 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237972() {
    super(7, 4, 0, 0, 1, 0);
  }
}
