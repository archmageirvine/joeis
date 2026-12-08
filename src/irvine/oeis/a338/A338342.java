package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338342 Numbers k such that A338338(k) is a prime p in the middle of a run of three terms in A338338 that are divisible by p.
 * divisible by p.
 * @author Gregory Morse
 */
public class A338342 extends PrimeTerms {

  /** Construct the sequence. */
  public A338342() {
    super(new A338338(), 2, true);
  }
}
