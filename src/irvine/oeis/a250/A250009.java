package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250009
 * @author Gregory Morse
 */
public class A250009 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250009() {
    super(4, 6, Condition.TIE, 3, false);
  }
}
