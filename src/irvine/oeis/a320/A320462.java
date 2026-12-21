package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320462 MM-numbers of labeled multigraphs with loops spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320462 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320462() {
    super(false, false, k -> k == 2);
  }
}
