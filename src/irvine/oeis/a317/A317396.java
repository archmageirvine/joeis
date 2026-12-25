package irvine.oeis.a317;

import irvine.oeis.FilterPositionSequence;

/**
 * A317396 Positive integers that have exactly six representations of the form 1 + p1 * (1 + p2* ... * (1 + p_j)...), where [p1, ..., p_j] is a (possibly empty) list of distinct primes.
 * @author Gregory Morse
 */
public class A317396 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A317396() {
    super(1, 1, new A317241(), 6);
  }
}
