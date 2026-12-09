package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238044 Number of (n+1)X(6+1) 0..2 arrays with the upper median minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238044 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238044() {
    super(7, 3, 0, -1, 1, 0);
  }
}
