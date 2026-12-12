package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199896
 * @author Gregory Morse
 */
public class A199896 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199896() {
    super(6, Rule.NO_SAME_NONZERO_SIGN);
  }
}
