package irvine.oeis.a207;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a034.A034961;

/**
 * A207637 Squarefree sums of 3 successive primes.
 * @author Gregory Morse
 */
public class A207637 extends FilterSequence {

  /** Construct the sequence. */
  public A207637() {
    super(1, new A034961(), Predicates.SQUARE_FREE::is);
  }
}
