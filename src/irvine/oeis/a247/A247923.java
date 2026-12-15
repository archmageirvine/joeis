package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247923
 * @author Gregory Morse
 */
public class A247923 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247923() {
    super(5, 5, Condition.PAIRS, 0, true);
  }
}
