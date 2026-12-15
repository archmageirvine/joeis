package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250012
 * @author Gregory Morse
 */
public class A250012 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250012() {
    super(7, 6, Condition.TIE, 3, false);
  }
}
