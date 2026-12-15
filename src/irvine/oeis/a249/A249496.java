package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249496
 * @author Gregory Morse
 */
public class A249496 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249496() {
    super(8, 6, Condition.MEAN, 1, true);
  }
}
