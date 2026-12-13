package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199527 Number of -5..5 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Gregory Morse
 */
public class A199527 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199527() {
    super(5, Rule.NO_ADJACENT_ZERO);
  }
}
