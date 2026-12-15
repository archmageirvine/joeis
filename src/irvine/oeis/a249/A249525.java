package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249525
 * @author Gregory Morse
 */
public class A249525 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249525() {
    super(4, 6, Condition.MEAN, 1, false);
  }
}
