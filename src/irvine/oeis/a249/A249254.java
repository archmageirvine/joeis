package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249254
 * @author Gregory Morse
 */
public class A249254 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249254() {
    super(8, 7, Condition.MEAN, 2, true);
  }
}
