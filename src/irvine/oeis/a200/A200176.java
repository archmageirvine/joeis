package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200176
 * @author Gregory Morse
 */
public class A200176 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200176() {
    super(3, Rule.SAWTOOTH);
  }
}
