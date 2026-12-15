package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249232
 * @author Gregory Morse
 */
public class A249232 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249232() {
    super(8, 6, Condition.MEAN, 2, false);
  }
}
