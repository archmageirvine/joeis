package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250076
 * @author Gregory Morse
 */
public class A250076 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250076() {
    super(4, 6, Condition.TIE, 2, true);
  }
}
