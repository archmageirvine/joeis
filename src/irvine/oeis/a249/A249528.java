package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249528
 * @author Gregory Morse
 */
public class A249528 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249528() {
    super(7, 6, Condition.MEAN, 1, false);
  }
}
