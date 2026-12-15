package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250332
 * @author Gregory Morse
 */
public class A250332 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250332() {
    super(5, 6, Condition.TIE, 3, true);
  }
}
