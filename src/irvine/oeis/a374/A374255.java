package irvine.oeis.a374;

import irvine.oeis.PrimeFactorRuns;

/**
 * A374255 Sum of prime factors of n (with multiplicity) minus the greatest possible sum of run-compression of a permutation of the prime factors of n.
 * @author Gregory Morse
 */
public class A374255 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A374255() {
    super(1, p -> p, true);
  }
}
