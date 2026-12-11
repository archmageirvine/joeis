package irvine.oeis.a089;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A089144 Primes p such that 6*p-5 and 6*p-1 are primes.
 * @author Gregory Morse
 */
public class A089144 extends FilterSequence {

  /** Construct the sequence. */
  public A089144() {
    super(1, new A000040(), p -> Predicates.PRIME.is(p.multiply(6).subtract(5))
      && Predicates.PRIME.is(p.multiply(6).subtract(1)));
  }
}
