package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249211
 * @author Gregory Morse
 */
public class A249211 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249211() {
    super(8, 7, Condition.MEAN, 2, false);
  }
}
