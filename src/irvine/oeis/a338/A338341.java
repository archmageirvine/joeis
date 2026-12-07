package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338341 Primes p in A338338 that occur in the middle of a run of three terms in A338338 that are divisible by p.
 * @author Gregory Morse
 */
public class A338341 extends PrimeTerms {

  /** Construct the sequence. */
  public A338341() {
    super(new A338338(), 2, false);
  }
}
