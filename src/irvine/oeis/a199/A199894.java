package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199894
 * @author Gregory Morse
 */
public class A199894 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199894() {
    super(4, Rule.NO_SAME_NONZERO_SIGN);
  }
}
