package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249195
 * @author Gregory Morse
 */
public class A249195 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249195() {
    super(7, 7, Condition.MEAN, 3, false);
  }
}
