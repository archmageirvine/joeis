package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320461 MM-numbers of labeled graphs with loops spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320461 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320461() {
    super(true, false, k -> k == 2);
  }
}
