package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249655
 * @author Gregory Morse
 */
public class A249655 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249655() {
    super(8, 5, Condition.MEAN, 1, true);
  }
}
