package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237932 Number of (n+1)X(2+1) 0..3 arrays with the upper median plus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237932 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237932() {
    super(3, 4, -1, 1, 1, 0);
  }
}
