package irvine.oeis.a387;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a035.A035497;

/**
 * A387240 Lesser of twin happy primes.
 * @author Gregory Morse
 */
public class A387240 extends FilterSequence {

  /** Construct the sequence. */
  public A387240() {
    super(1, new A035497(), p -> p.add(2).isProbablePrime() && Predicates.HAPPY.is(p.add(2)));
  }
}
