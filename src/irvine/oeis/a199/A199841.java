package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199841
 * @author Gregory Morse
 */
public class A199841 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199841() {
    super(2, Rule.RISE_AT_MOST_ONE);
  }
}
