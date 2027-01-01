package irvine.oeis.a226;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A226993 Primes p such that 2p - 1 and 2p + 1 are squarefree.
 * @author Gregory Morse
 */
public class A226993 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A226993() {
    super(1, p -> Predicates.SQUARE_FREE.is(p.multiply2().subtract(1)) && Predicates.SQUARE_FREE.is(p.multiply2().add(1)));
  }
}
