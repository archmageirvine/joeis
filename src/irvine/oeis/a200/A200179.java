package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200179
 * @author Gregory Morse
 */
public class A200179 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200179() {
    super(6, Rule.SAWTOOTH);
  }
}
