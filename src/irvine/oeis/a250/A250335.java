package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250335
 * @author Gregory Morse
 */
public class A250335 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250335() {
    super(8, 6, Condition.TIE, 3, true);
  }
}
