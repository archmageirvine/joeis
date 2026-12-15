package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249287
 * @author Gregory Morse
 */
public class A249287 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249287() {
    super(6, 4, Condition.MEAN, 1, false);
  }
}
