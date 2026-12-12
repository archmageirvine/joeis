package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199845
 * @author Gregory Morse
 */
public class A199845 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199845() {
    super(6, Rule.RISE_AT_MOST_ONE);
  }
}
