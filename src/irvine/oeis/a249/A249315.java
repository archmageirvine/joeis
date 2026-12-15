package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249315
 * @author Gregory Morse
 */
public class A249315 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249315() {
    super(5, 7, Condition.MEAN, 1, false);
  }
}
