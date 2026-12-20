package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A339542 Primes p such that A339541(p) is prime.
 * @author Gregory Morse
 */
public class A339542 extends FilterSequence {

  /** Construct the sequence. */
  public A339542() {
    super(1, new A000040(), p -> Predicates.PRIME.is(A339541.step(p.longValueExact())));
  }
}
