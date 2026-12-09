package irvine.oeis.a238;

import irvine.oeis.AdjacentRankedBlockSequence;

/**
 * A238308 Number of (n+1)X(3+1) 0..3 arrays with the maximum minus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238308 extends AdjacentRankedBlockSequence {

  /** Construct the sequence. */
  public A238308() {
    super(4, 4, 0, -1, 0, 1);
  }
}
