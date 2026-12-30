package irvine.oeis.a231;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A231073 Primes whose English name has a prime number of words.
 * @author Gregory Morse
 */
public class A231073 extends FilterSequence {

  /** Construct the sequence. */
  public A231073() {
    super(1, new A000040(), k -> Predicates.PRIME.is(A231072.words(k.intValueExact())));
  }
}
