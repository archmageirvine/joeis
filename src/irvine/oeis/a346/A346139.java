package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;

/**
 * A346139 Numbers k that require fewer than k steps to reach 1 under the 3x+1 map.
 * @author Gregory Morse
 */
public class A346139 extends Sequence1 {

  private final A006577 mSteps = new A006577();
  private long mN = 0;

  @Override
  public Z next() {
    while (mSteps.next().compareTo(Z.valueOf(++mN)) >= 0) {
      // Continue until the stopping time is less than the starting value.
    }
    return Z.valueOf(mN);
  }
}
