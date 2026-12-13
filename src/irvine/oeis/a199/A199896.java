package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199896 Number of -6..6 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199896 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199896() {
    super(6, Rule.NO_SAME_NONZERO_SIGN);
  }
}
