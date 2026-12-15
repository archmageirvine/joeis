package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250153
 * @author Gregory Morse
 */
public class A250153 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250153() {
    super(8, 7, Condition.TIE, 2, true);
  }
}
