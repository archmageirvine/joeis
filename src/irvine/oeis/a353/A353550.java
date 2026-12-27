package irvine.oeis.a353;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeGapRun;

/**
 * A353550 Primes having cube prime gaps to both neighbor primes.
 * @author Gregory Morse
 */
public class A353550 extends PrimeGapRun {

  /** Construct the sequence. */
  public A353550() {
    super(1, 2, 1, Predicates.CUBE::is);
  }
}
