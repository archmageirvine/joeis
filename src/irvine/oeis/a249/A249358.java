package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249358
 * @author Gregory Morse
 */
public class A249358 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249358() {
    super(8, 7, Condition.MEAN, 1, true);
  }
}
