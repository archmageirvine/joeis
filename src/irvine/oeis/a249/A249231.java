package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249231
 * @author Gregory Morse
 */
public class A249231 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249231() {
    super(7, 6, Condition.MEAN, 2, false);
  }
}
