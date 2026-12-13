package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199525 Number of -3..3 arrays x(0..n-1) of n elements with zero sum and no two consecutive zero elements.
 * @author Gregory Morse
 */
public class A199525 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199525() {
    super(3, Rule.NO_ADJACENT_ZERO);
  }
}
