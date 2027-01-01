package irvine.oeis.a330;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A330600 Primes p such that the sum of (p mod d) for nonzero digits d of p is prime.
 * @author Gregory Morse
 */
public class A330600 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A330600() {
    super(1, p -> Predicates.PRIME.is(p.toString().chars().filter(c -> c != '0').mapToLong(c -> p.mod(c - '0')).sum()));
  }
}
