package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249083
 * @author Gregory Morse
 */
public class A249083 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249083() {
    super(7, 6, Condition.MEAN, 2, true);
  }
}
