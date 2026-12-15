package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250372
 * @author Gregory Morse
 */
public class A250372 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250372() {
    super(8, 7, Condition.TIE, 3, true);
  }
}
