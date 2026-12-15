package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248998
 * @author Gregory Morse
 */
public class A248998 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248998() {
    super(6, 5, Condition.MEAN, 2, false);
  }
}
