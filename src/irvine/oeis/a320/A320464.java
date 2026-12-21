package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320464 MM-numbers of labeled multi-hypergraphs with no singletons spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320464 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320464() {
    super(false, true, k -> k >= 2);
  }
}
