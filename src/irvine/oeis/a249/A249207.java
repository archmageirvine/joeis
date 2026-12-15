package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249207
 * @author Gregory Morse
 */
public class A249207 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249207() {
    super(4, 7, Condition.MEAN, 2, false);
  }
}
