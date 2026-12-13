package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199529 Number of -7..7 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Gregory Morse
 */
public class A199529 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199529() {
    super(7, Rule.NO_ADJACENT_ZERO);
  }
}
