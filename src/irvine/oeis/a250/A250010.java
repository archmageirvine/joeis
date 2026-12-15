package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250010
 * @author Gregory Morse
 */
public class A250010 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250010() {
    super(5, 6, Condition.TIE, 3, false);
  }
}
