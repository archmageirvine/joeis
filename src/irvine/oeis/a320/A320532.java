package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320532 MM-numbers of labeled hypergraphs with multiset edges and no singletons spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320532 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320532() {
    super(true, false, k -> k >= 2);
  }
}
