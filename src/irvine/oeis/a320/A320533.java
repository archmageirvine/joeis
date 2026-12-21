package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320533 MM-numbers of labeled multi-hypergraphs with multiset edges and no singletons spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320533 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320533() {
    super(false, false, k -> k >= 2);
  }
}
