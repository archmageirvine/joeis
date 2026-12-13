package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199842
 * @author Gregory Morse
 */
public class A199842 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199842() {
    super(3, Rule.RISE_AT_MOST_ONE);
  }
}
