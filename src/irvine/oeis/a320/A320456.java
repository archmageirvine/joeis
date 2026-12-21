package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320456 Numbers whose multiset multisystem spans an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320456 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320456() {
    super(false, false, k -> true);
  }
}
