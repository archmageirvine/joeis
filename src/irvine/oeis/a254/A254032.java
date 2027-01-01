package irvine.oeis.a254;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A254032 a(0)=0, a(1)=1; for n &gt;= 2, a(n) is the smallest prime factor of a(n-1) + a(n-2) not already in the sequence or, if there is no such prime, a(n) = a(n-1) + a(n-2).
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
