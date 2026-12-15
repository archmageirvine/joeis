package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249191
 * @author Gregory Morse
 */
public class A249191 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249191() {
    super(3, 7, Condition.MEAN, 3, false);
  }
}
