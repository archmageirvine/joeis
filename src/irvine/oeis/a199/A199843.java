package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199843
 * @author Gregory Morse
 */
public class A199843 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199843() {
    super(4, Rule.RISE_AT_MOST_ONE);
  }
}
