package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249465
 * @author Gregory Morse
 */
public class A249465 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249465() {
    super(8, 5, Condition.MEAN, 1, false);
  }
}
