package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250013
 * @author Gregory Morse
 */
public class A250013 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250013() {
    super(8, 6, Condition.TIE, 3, false);
  }
}
