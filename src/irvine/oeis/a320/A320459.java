package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320459 MM-numbers of labeled multigraphs spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320459 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320459() {
    super(false, true, k -> k == 2);
  }
}
