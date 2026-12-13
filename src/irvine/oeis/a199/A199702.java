package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199702 Number of -6..6 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199702 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199702() {
    super(6, Rule.DISTINCT);
  }
}
