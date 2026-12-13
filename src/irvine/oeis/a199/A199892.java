package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199892 Number of -2..2 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not both strictly positive and not both strictly negative.
 * @author Gregory Morse
 */
public class A199892 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199892() {
    super(2, Rule.NO_SAME_NONZERO_SIGN);
  }
}
