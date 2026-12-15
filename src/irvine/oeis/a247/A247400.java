package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247400
 * @author Gregory Morse
 */
public class A247400 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247400() {
    super(5, 5, Condition.PAIRS, 0, false);
  }
}
