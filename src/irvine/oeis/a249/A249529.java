package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249529
 * @author Gregory Morse
 */
public class A249529 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249529() {
    super(8, 6, Condition.MEAN, 1, false);
  }
}
