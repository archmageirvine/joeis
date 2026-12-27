package irvine.oeis.a353;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeGapRun;

/**
 * A353088 Primes having square prime gaps to both neighbor primes.
 * @author Gregory Morse
 */
public class A353088 extends PrimeGapRun {

  /** Construct the sequence. */
  public A353088() {
    super(1, 2, 1, Predicates.SQUARE::is);
  }
}
