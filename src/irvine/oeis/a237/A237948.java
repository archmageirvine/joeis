package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237948 Number of (n+1)X(3+1) 0..3 arrays with the maximum plus the upper median plus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237948 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237948() {
    super(4, 4, 0, 1, 1, 1);
  }
}
