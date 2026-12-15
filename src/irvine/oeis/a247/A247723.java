package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247723
 * @author Gregory Morse
 */
public class A247723 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247723() {
    super(6, 4, Condition.PAIRS, 0, false);
  }
}
