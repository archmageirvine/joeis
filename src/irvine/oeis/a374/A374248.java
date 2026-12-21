package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.PrimeFactorRuns;

/**
 * A374248 Sum of prime indices of n (with multiplicity) minus the greatest possible sum of run-compression of a permutation of the prime indices of n.
 * @author Gregory Morse
 */
public class A374248 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A374248() {
    super(1, Functions.PRIME_PI::z, true);
  }
}
