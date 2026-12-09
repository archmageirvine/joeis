package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237960 Number of (n+1)X(3+1) 0..2 arrays with the maximum plus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237960 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237960() {
    super(4, 3, -1, 1, 0, 1);
  }
}
