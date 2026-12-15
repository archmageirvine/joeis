package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248066
 * @author Gregory Morse
 */
public class A248066 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248066() {
    super(7, 6, Condition.MEAN, 3, true);
  }
}
