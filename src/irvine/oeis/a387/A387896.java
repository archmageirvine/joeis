package irvine.oeis.a387;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a035.A035497;

/**
 * A387896 Lesser of cousin happy primes.
 * @author Gregory Morse
 */
public class A387896 extends FilterSequence {

  /** Construct the sequence. */
  public A387896() {
    super(1, new A035497(), p -> p.add(4).isProbablePrime() && Predicates.HAPPY.is(p.add(4)));
  }
}
