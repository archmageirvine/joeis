package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250080
 * @author Gregory Morse
 */
public class A250080 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250080() {
    super(8, 6, Condition.TIE, 2, true);
  }
}
