package irvine.oeis.a338;

import irvine.oeis.GreedyPrimeRuns.PrimeTerms;

/**
 * A338345 Numbers k such that A338338(k) is a prime.
 * @author Gregory Morse
 */
public class A338345 extends PrimeTerms {

  /** Construct the sequence. */
  public A338345() {
    super(new A338338(), 0, true);
  }
}
