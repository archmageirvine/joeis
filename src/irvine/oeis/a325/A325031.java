package irvine.oeis.a325;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325031 Numbers divisible by all prime indices of their prime indices.
 * @author Gregory Morse
 */
public class A325031 extends FilterSequence {
  /** Construct the sequence. */
  public A325031() {
    super(1, new A000027(), k -> PrimeIndexProfiles.secondLevelDivisibility(k, true));
  }
}
