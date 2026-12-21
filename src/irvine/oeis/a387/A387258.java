package irvine.oeis.a387;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a035.A035497;

/**
 * A387258 Lesser of sexy happy primes.
 * @author Gregory Morse
 */
public class A387258 extends FilterSequence {

  /** Construct the sequence. */
  public A387258() {
    super(1, new A035497(), p -> p.add(6).isProbablePrime() && Predicates.HAPPY.is(p.add(6)));
  }
}
