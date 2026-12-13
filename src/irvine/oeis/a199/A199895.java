package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199895 Number of -5..5 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199895 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199895() {
    super(5, Rule.NO_SAME_NONZERO_SIGN);
  }
}
