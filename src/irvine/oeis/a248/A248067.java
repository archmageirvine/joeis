package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248067
 * @author Gregory Morse
 */
public class A248067 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248067() {
    super(8, 6, Condition.MEAN, 3, true);
  }
}
