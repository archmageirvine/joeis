package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247403
 * @author Gregory Morse
 */
public class A247403 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247403() {
    super(8, 5, Condition.PAIRS, 0, false);
  }
}
