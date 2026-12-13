package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199893 Number of -3..3 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199893 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199893() {
    super(3, Rule.NO_SAME_NONZERO_SIGN);
  }
}
