package irvine.oeis.a374;

import irvine.oeis.PrimeFactorRuns;

/**
 * A374250 Greatest sum of run-compression of a permutation of the prime factors of n.
 * @author Gregory Morse
 */
public class A374250 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A374250() {
    super(1, p -> p, false);
  }
}
