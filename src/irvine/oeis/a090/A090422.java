package irvine.oeis.a090;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A090422 Primes that cannot be written in binary representation as concatenation of other primes.
 * @author Gregory Morse
 */
public class A090422 extends FilterSequence {

  /** Construct the sequence. */
  public A090422() {
    super(1, new A090420(), v -> Predicates.PRIME.is(v));
  }
}
