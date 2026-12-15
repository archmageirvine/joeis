package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249464
 * @author Gregory Morse
 */
public class A249464 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249464() {
    super(7, 5, Condition.MEAN, 1, false);
  }
}
