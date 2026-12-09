package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238043 Number of (n+1)X(5+1) 0..2 arrays with the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238043 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238043() {
    super(6, 3, 0, -1, 1, 0);
  }
}
