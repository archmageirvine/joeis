package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237908 Number of (n+1)X(4+1) 0..3 arrays with the maximum minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237908 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237908() {
    super(5, 4, 0, 0, -1, 1);
  }
}
