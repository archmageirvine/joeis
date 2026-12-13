package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199526 Number of -4..4 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Gregory Morse
 */
public class A199526 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199526() {
    super(4, Rule.NO_ADJACENT_ZERO);
  }
}
