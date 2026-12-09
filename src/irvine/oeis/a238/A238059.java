package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238059 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238059 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238059() {
    super(3, 4, 0, 1, -1, 1);
  }
}
