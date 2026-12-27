package irvine.oeis.a040;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.FirstPrimeRun;

/**
 * A040104 First ten consecutive primes which are emirps.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A040104 extends FirstPrimeRun {

  /** Construct the sequence. */
  public A040104() {
    super(1, 10, p -> Predicates.EMIRP.is(10, p));
  }
}
