package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250331
 * @author Gregory Morse
 */
public class A250331 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250331() {
    super(4, 6, Condition.TIE, 3, true);
  }
}
