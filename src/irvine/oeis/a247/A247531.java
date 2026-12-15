package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247531
 * @author Gregory Morse
 */
public class A247531 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247531() {
    super(7, 4, Condition.PAIRS, 0, true);
  }
}
