package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249228
 * @author Gregory Morse
 */
public class A249228 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249228() {
    super(4, 6, Condition.MEAN, 2, false);
  }
}
