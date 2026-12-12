package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199844
 * @author Gregory Morse
 */
public class A199844 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199844() {
    super(5, Rule.RISE_AT_MOST_ONE);
  }
}
