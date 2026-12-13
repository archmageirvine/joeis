package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199524 Number of -2..2 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199524 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199524() {
    super(2, Rule.NO_ADJACENT_ZERO);
  }
}
