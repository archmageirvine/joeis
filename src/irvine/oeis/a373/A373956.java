package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.PrimeFactorRuns;

/**
 * A373956 Greatest sum of run-compression of a permutation of the prime indices of n.
 * @author Gregory Morse
 */
public class A373956 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A373956() {
    super(1, Functions.PRIME_PI::z, false);
  }
}
