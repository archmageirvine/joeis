package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A323066 Numbers whose binary complement (A035327) is a square.
 * @author Gregory Morse
 */
public class A323066 extends Sequence1 {

  private Z mLimit = Z.ZERO;
  private Z mRoot = Z.ZERO;

  @Override
  public Z next() {
    if (mRoot.signum() < 0) {
      mRoot = mLimit.sqrt();
      mLimit = mLimit.multiply2().add(1);
    }
    final Z res = mLimit.subtract(mRoot.square());
    mRoot = mRoot.subtract(1);
    return res;
  }
}
