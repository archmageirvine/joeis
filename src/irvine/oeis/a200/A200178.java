package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200178
 * @author Gregory Morse
 */
public class A200178 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200178() {
    super(5, Rule.SAWTOOTH);
  }
}
