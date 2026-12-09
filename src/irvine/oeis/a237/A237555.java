package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237555 Number of (n+1)X(6+1) 0..2 arrays with the maximum minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237555 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237555() {
    super(7, 3, 0, 0, -1, 1);
  }
}
