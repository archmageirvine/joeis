package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.PrimeFactorRuns;

/**
 * A374246 Number of prime factors of n counted with multiplicity (A001222) minus the greatest number of runs possible in a permutation of them (A373957).
 * @author Gregory Morse
 */
public class A374246 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A374246() {
    super(1, p -> Z.ONE, true);
  }
}
