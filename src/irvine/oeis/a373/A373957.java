package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.PrimeFactorRuns;

/**
 * A373957 Greatest number of runs in a permutation of the prime factors of n.
 * @author Gregory Morse
 */
public class A373957 extends PrimeFactorRuns {

  /** Construct the sequence. */
  public A373957() {
    super(1, p -> Z.ONE, false);
  }
}
