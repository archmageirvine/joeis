package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A324477 k appears t+1 times, where t = A364377(k) is the number of trailing zeros in the greedy Jacobsthal representation of k, A265747(k).
 * @author Gregory Morse
 */
public class A324477 extends Sequence1 {

  private Z mN = Z.ZERO;
  private int mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mN = mN.add(1);
      mRemaining = 1 + JacobsthalRepresentations.trailingZeros(mN);
    }
    --mRemaining;
    return mN;
  }
}
