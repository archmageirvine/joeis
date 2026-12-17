package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexChoices;
import irvine.oeis.Sequence0;

/**
 * A367771 Number of ways to choose a different prime index of each prime index of 2n + 1.
 * @author Gregory Morse
 */
public class A367771 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final int[] p = PrimeIndexChoices.indices(mN += 2);
    return PrimeIndexChoices.positions(p);
  }
}
