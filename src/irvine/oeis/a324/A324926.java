package irvine.oeis.a324;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A324926 Numbers not divisible by any prime indices of their prime indices.
 * @author Gregory Morse
 */
public class A324926 extends FilterSequence {
  /** Construct the sequence. */
  public A324926() {
    super(1, new A000027(), k -> PrimeIndexProfiles.secondLevelDivisibility(k, false));
  }
}
