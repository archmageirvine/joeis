package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250077
 * @author Gregory Morse
 */
public class A250077 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250077() {
    super(5, 6, Condition.TIE, 2, true);
  }
}
