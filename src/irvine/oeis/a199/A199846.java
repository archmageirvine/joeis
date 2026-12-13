package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199846
 * @author Gregory Morse
 */
public class A199846 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199846() {
    super(7, Rule.RISE_AT_MOST_ONE);
  }
}
