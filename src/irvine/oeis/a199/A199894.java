package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199894 Number of -4..4 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199894 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199894() {
    super(4, Rule.NO_SAME_NONZERO_SIGN);
  }
}
