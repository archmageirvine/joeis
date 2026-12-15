package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247532
 * @author Gregory Morse
 */
public class A247532 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247532() {
    super(8, 4, Condition.PAIRS, 0, true);
  }
}
