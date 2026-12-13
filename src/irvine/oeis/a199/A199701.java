package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199701 Number of -5..5 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199701 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199701() {
    super(5, Rule.DISTINCT);
  }
}
