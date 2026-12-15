package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250011
 * @author Gregory Morse
 */
public class A250011 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250011() {
    super(6, 6, Condition.TIE, 3, false);
  }
}
