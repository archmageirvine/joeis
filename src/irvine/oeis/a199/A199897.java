package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199897 Number of -7..7 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199897 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199897() {
    super(7, Rule.NO_SAME_NONZERO_SIGN);
  }
}
