package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200177
 * @author Gregory Morse
 */
public class A200177 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200177() {
    super(4, Rule.SAWTOOTH);
  }
}
