package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249230
 * @author Gregory Morse
 */
public class A249230 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249230() {
    super(6, 6, Condition.MEAN, 2, false);
  }
}
