package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A387111 Number of ways to choose a sequence of distinct positive integers, one in the initial interval of each prime index of n.
 * @author Gregory Morse
 */
public class A387111 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return PrimeIndexChoices.intervals(p);
  }
}
