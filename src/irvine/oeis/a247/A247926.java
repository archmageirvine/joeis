package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247926
 * @author Gregory Morse
 */
public class A247926 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247926() {
    super(8, 5, Condition.PAIRS, 0, true);
  }
}
