package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338339 Primes p in A338338 that occur at the start of a run of three terms in A338338 that are divisible by p.
 * @author Gregory Morse
 */
public class A338339 extends PrimeTerms {

  /** Construct the sequence. */
  public A338339() {
    super(new A338338(), 1, false);
  }
}
