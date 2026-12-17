package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence1;

/**
 * A355733 Number of multisets that can be obtained by choosing a divisor of each prime index of n.
 * @author Gregory Morse
 */
public class A355733 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(++mN);
    return PrimeIndexChoices.multisets(p, false);
  }
}
