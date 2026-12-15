package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249463
 * @author Gregory Morse
 */
public class A249463 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249463() {
    super(6, 5, Condition.MEAN, 1, false);
  }
}
