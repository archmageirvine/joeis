package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200175
 * @author Gregory Morse
 */
public class A200175 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200175() {
    super(2, Rule.SAWTOOTH);
  }
}
