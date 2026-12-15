package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250055
 * @author Gregory Morse
 */
public class A250055 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250055() {
    super(5, 7, Condition.TIE, 2, false);
  }
}
