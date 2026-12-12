package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199895
 * @author Gregory Morse
 */
public class A199895 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199895() {
    super(5, Rule.NO_SAME_NONZERO_SIGN);
  }
}
