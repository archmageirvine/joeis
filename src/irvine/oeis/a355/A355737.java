package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A355737 Number of ways to choose a sequence of divisors, one of each prime index of n (with multiplicity), such that the result has no common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A355737 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return PrimeIndexChoices.coprime(p);
  }
}
