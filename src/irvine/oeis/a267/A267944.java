package irvine.oeis.a267;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267944 Primes that are a prime power minus two.
 * @author Gregory Morse
 */
public class A267944 extends FilterSequence {

  /** Construct the sequence. */
  public A267944() {
    super(1, new A000040(), n -> Predicates.PRIME_POWER.is(n.add(2)));
  }
}
