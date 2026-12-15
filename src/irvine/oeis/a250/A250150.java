package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250150
 * @author Gregory Morse
 */
public class A250150 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250150() {
    super(5, 7, Condition.TIE, 2, true);
  }
}
