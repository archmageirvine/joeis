package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247401
 * @author Gregory Morse
 */
public class A247401 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247401() {
    super(6, 5, Condition.PAIRS, 0, false);
  }
}
