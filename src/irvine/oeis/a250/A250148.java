package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250148
 * @author Gregory Morse
 */
public class A250148 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250148() {
    super(3, 7, Condition.TIE, 2, true);
  }
}
