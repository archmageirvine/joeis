package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199700 Number of -4..4 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199700 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199700() {
    super(4, Rule.DISTINCT);
  }
}
