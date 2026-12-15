package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250369
 * @author Gregory Morse
 */
public class A250369 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250369() {
    super(5, 7, Condition.TIE, 3, true);
  }
}
