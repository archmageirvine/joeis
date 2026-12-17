package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A355744 Number of multisets that can be obtained by choosing a prime factor of each prime index of n.
 * @author Gregory Morse
 */
public class A355744 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return PrimeIndexChoices.multisets(p, true);
  }
}
