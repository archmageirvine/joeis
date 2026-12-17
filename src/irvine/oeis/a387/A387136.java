package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A387136 Number of ways to choose a sequence of distinct prime factors, one of each prime index of 2n - 1.
 * @author Gregory Morse
 */
public class A387136 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(mN += 2);
    return PrimeIndexChoices.distinct(p, true);
  }
}
