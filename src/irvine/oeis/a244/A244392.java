package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A244392 Primes p such that p + (p reversed) is a palindrome.
 * @author Gregory Morse
 */
public class A244392 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A244392() {
    super(1, p -> Predicates.PALINDROME.is(p.add(Functions.REVERSE.z(p))));
  }
}
