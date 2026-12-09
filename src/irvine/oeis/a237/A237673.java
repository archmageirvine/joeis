package irvine.oeis.a237;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A237673 Number of (n+1)X(2+1) 0..3 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237673 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A237673() {
    super(3, 4, 1, 0, 1, 1);
  }
}
