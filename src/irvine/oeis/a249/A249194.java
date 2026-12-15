package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249194
 * @author Gregory Morse
 */
public class A249194 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249194() {
    super(6, 7, Condition.MEAN, 3, false);
  }
}
