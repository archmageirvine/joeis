package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247924
 * @author Gregory Morse
 */
public class A247924 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247924() {
    super(6, 5, Condition.PAIRS, 0, true);
  }
}
