package irvine.oeis.a127;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006666;
import irvine.oeis.a006.A006667;

/**
 * A127789 Record indices of 2^h(n)/(3^t(n)*n), where h and t are the number of halving resp. tripling steps in the '3x + 1' problem.
 * @author Gregory Morse
 */
public class A127789 extends Sequence1 {

  private final A006666 mHalves = new A006666();
  private final A006667 mTriples = new A006667();
  private Z mN = Z.ZERO;
  protected Q mRecord;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final Q ratio = new Q(mN.multiply(Z.THREE.pow(mTriples.next())), Z.ONE.shiftLeft(mHalves.next().longValueExact()));
      if (mRecord == null || ratio.compareTo(mRecord) < 0) {
        mRecord = ratio;
        return mN;
      }
    }
  }
}
