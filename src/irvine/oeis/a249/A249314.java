package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249314
 * @author Gregory Morse
 */
public class A249314 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249314() {
    super(4, 7, Condition.MEAN, 1, false);
  }
}
