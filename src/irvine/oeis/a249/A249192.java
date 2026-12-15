package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249192
 * @author Gregory Morse
 */
public class A249192 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249192() {
    super(4, 7, Condition.MEAN, 3, false);
  }
}
