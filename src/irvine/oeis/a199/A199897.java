package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199897
 * @author Gregory Morse
 */
public class A199897 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199897() {
    super(7, Rule.NO_SAME_NONZERO_SIGN);
  }
}
