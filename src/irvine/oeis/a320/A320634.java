package irvine.oeis.a320;

import irvine.oeis.SpanningMultisystems;

/**
 * A320634 Odd numbers whose multiset multisystem is a multiset partition spanning an initial interval of positive integers (odd = no empty sets).
 * @author Gregory Morse
 */
public class A320634 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A320634() {
    super(false, false, k -> k > 0);
  }
}
