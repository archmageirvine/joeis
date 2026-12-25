package irvine.oeis.a321;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.a000.A000027;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A321144 Irregular triangle where T(n,k) is the number of divisors of n whose prime indices sum to k.
 * @author Gregory Morse
 */
public class A321144 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A321144() {
    super(1, new A000027(), PrimeIndexProfiles::divisorWeights);
  }
}
