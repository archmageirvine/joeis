package irvine.oeis.a106;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A106350 Semiprimes indexed by primes.
 * @author Gregory Morse
 */
public class A106350 extends FilterSequence {

  /** Construct the sequence. */
  public A106350() {
    super(1, new A001358(), (k, n) -> Predicates.PRIME.is(k));
  }
}
