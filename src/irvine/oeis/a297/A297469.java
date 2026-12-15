package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297469
 * @author Gregory Morse
 */
public class A297469 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297469() {
    super(Rule.PREVIOUS_C, 1);
  }
}
