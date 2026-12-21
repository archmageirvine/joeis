package irvine.oeis.a322;

import irvine.oeis.SpanningPrimeIndices;

/**
 * A322703 Squarefree MM-numbers of strict uniform regular multiset systems spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A322703 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A322703() {
    super(true, p -> distinct(p), true);
  }
}
