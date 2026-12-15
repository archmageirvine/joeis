package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249526
 * @author Gregory Morse
 */
public class A249526 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249526() {
    super(5, 6, Condition.MEAN, 1, false);
  }
}
