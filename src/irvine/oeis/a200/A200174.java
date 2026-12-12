package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200174
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200174 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200174() {
    super(1, Rule.SAWTOOTH);
  }
}
