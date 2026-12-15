package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249209
 * @author Gregory Morse
 */
public class A249209 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249209() {
    super(6, 7, Condition.MEAN, 2, false);
  }
}
