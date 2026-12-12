package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199892
 * @author Gregory Morse
 */
public class A199892 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199892() {
    super(2, Rule.NO_SAME_NONZERO_SIGN);
  }
}
