package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238070 Number of (n+1)X(6+1) 0..3 arrays with the maximum minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238070 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238070() {
    super(7, 4, -1, 0, 0, 1);
  }
}
