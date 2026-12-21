package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320463 MM-numbers of labeled simple hypergraphs with no singletons spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320463 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320463() {
    super(true, true, k -> k >= 2);
  }
}
