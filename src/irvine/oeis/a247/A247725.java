package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247725
 * @author Gregory Morse
 */
public class A247725 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247725() {
    super(8, 4, Condition.PAIRS, 0, false);
  }
}
