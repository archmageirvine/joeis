package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338343 Primes p in A338338 that occur at the end of a run of three terms in A338338 that are divisible by p.
 * @author Gregory Morse
 */
public class A338343 extends PrimeTerms {

  /** Construct the sequence. */
  public A338343() {
    super(new A338338(), 3, false);
  }
}
