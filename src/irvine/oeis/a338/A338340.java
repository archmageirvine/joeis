package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338340 Numbers k such that A338338(k) is a prime p that starts a run of three terms in A338338 that are divisible by p.
 * divisible by p.
 * @author Gregory Morse
 */
public class A338340 extends PrimeTerms {

  /** Construct the sequence. */
  public A338340() {
    super(new A338338(), 1, true);
  }
}
