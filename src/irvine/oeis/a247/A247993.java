package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247993
 * @author Gregory Morse
 */
public class A247993 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247993() {
    super(7, 6, Condition.MEAN, 3, false);
  }
}
