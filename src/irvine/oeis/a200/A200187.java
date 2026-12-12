package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200187
 * @author Gregory Morse
 */
public class A200187 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200187() {
    super(3, Rule.ALTERNATING);
  }
}
