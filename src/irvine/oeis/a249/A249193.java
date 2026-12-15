package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249193
 * @author Gregory Morse
 */
public class A249193 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249193() {
    super(5, 7, Condition.MEAN, 3, false);
  }
}
