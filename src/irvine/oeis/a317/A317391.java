package irvine.oeis.a317;

import irvine.oeis.FilterPositionSequence;

/**
 * A317391 Positive integers that have a unique representation of the form 1 + p1 * (1 + p2* ... * (1 + p_j)...), where [p1, ..., p_j] is a (possibly empty) list of distinct primes.
 * @author Gregory Morse
 */
public class A317391 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A317391() {
    super(1, 1, new A317241(), 1);
  }
}
