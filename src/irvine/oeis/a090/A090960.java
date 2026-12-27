package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090960 Beginning with 1, least multiple of n such that every partial sum is a perfect cube.
 * @author Gregory Morse
 */
public class A090960 extends Sequence1 {

  private long mN = 0;
  private Z mSum = Z.ZERO;
  private Z mRoot = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    Z t;
    do {
      mRoot = mRoot.add(1);
      t = mRoot.pow(3).subtract(mSum);
    } while (t.mod(mN) != 0);
    mSum = mSum.add(t);
    return t;
  }
}
