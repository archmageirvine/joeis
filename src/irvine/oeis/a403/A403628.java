package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000225;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A403628 Perfect powers whose number of divisors is a power of 2.
 * @author Gregory Morse
 */
public class A403628 extends FilterSequence {

  /** Construct the sequence. */
  public A403628() {
    super(1, new RestrictedPrimeExponentSequence(1, new A000225().skip(2)), n -> n.isOne() || Predicates.POWER.is(n));
  }
}
