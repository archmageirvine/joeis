package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249289
 * @author Gregory Morse
 */
public class A249289 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249289() {
    super(8, 4, Condition.MEAN, 1, false);
  }
}
