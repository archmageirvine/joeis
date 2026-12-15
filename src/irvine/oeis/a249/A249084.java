package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249084
 * @author Gregory Morse
 */
public class A249084 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249084() {
    super(8, 6, Condition.MEAN, 2, true);
  }
}
