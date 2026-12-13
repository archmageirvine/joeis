package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199893
 * @author Gregory Morse
 */
public class A199893 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199893() {
    super(3, Rule.NO_SAME_NONZERO_SIGN);
  }
}
