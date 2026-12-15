package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247990
 * @author Gregory Morse
 */
public class A247990 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247990() {
    super(4, 6, Condition.MEAN, 3, false);
  }
}
