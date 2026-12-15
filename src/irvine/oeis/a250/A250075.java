package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250075
 * @author Gregory Morse
 */
public class A250075 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250075() {
    super(3, 6, Condition.TIE, 2, true);
  }
}
