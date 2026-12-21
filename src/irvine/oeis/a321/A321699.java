package irvine.oeis.a321;

import irvine.oeis.SpanningPrimeIndices;

/**
 * A321699 MM-numbers of uniform regular multiset multisystems spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A321699 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A321699() {
    super(true, p -> true, true);
  }
}
