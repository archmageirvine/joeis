package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247925
 * @author Gregory Morse
 */
public class A247925 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247925() {
    super(7, 5, Condition.PAIRS, 0, true);
  }
}
