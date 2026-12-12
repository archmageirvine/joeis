package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200180
 * @author Gregory Morse
 */
public class A200180 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200180() {
    super(7, Rule.SAWTOOTH);
  }
}
