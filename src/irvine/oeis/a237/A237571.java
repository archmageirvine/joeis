package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237571 Number of (n+1)X(3+1) 0..3 arrays with the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237571 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237571() {
    super(4, 4, 0, -1, 1, 0);
  }
}
