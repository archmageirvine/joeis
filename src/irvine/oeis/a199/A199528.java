package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199528 Number of -6..6 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Gregory Morse
 */
public class A199528 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199528() {
    super(6, Rule.NO_ADJACENT_ZERO);
  }
}
