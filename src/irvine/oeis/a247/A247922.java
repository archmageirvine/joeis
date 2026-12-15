package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247922
 * @author Gregory Morse
 */
public class A247922 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247922() {
    super(4, 5, Condition.PAIRS, 0, true);
  }
}
