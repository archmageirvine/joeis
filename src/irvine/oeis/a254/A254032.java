package irvine.oeis.a254;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A254032
 * @author Gregory Morse
 */
public class A254032 extends Sequence0 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z res = mA;
    final Z sum = mA.add(mB);
    mA = mB;
    mB = sum;
    for (final Z p : Jaguar.factor(sum).toZArray()) {
      if (mSeen.add(p)) {
        mB = p;
        break;
      }
    }
    return res;
  }
}
