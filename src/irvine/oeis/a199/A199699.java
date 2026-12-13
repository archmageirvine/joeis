package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199699 Number of -3..3 arrays x(0..n-1) of n elements with zero sum and no two neighbors equal.
 * @author Gregory Morse
 */
public class A199699 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199699() {
    super(3, Rule.DISTINCT);
  }
}
