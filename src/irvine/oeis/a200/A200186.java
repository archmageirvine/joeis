package irvine.oeis.a200;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A200186
 * @author Gregory Morse
 */
public class A200186 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A200186() {
    super(2, Rule.ALTERNATING);
  }
}
