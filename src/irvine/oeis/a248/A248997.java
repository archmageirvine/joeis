package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248997
 * @author Gregory Morse
 */
public class A248997 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248997() {
    super(5, 5, Condition.MEAN, 2, false);
  }
}
