package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249524
 * @author Gregory Morse
 */
public class A249524 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249524() {
    super(3, 6, Condition.MEAN, 1, false);
  }
}
