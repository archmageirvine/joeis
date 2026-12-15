package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249461
 * @author Gregory Morse
 */
public class A249461 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249461() {
    super(4, 5, Condition.MEAN, 1, false);
  }
}
