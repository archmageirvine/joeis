package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320458 MM-numbers of labeled simple graphs spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320458 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320458() {
    super(true, true, k -> k == 2);
  }
}
