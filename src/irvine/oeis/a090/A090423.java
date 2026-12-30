package irvine.oeis.a090;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a257.A257318;

/**
 * A090423 Primes that can be written in binary representation as concatenation of other primes.
 * @author Gregory Morse
 */
public class A090423 extends FilterSequence {

  /** Construct the sequence. */
  public A090423() {
    super(1, new A257318(), v -> Predicates.PRIME.is(v));
  }
}
