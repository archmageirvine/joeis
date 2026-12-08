package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338344 Numbers k such that A338338(k) is a prime p that ends a run of three terms in A338338 that are divisible by p.
 * by p.
 * @author Gregory Morse
 */
public class A338344 extends PrimeTerms {

  /** Construct the sequence. */
  public A338344() {
    super(new A338338(), 3, true);
  }
}
