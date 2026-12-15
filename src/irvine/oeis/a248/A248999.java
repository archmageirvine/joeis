package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248999
 * @author Gregory Morse
 */
public class A248999 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248999() {
    super(7, 5, Condition.MEAN, 2, false);
  }
}
