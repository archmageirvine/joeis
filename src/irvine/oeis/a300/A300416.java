package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a055.A055664;

/**
 * A300416 Number of prime Eisenstein integers z = x - y*w^2 with |z| &lt;= n and where w = -1/2 + i*sqrt(3)/2 is a primitive cube root of unity.
 * @author Gregory Morse
 */
public class A300416 extends Sequence1 {

  private final A055664 mNorms = new A055664();
  private Z mNext = mNorms.next();
  private long mN = 0;
  private Z mCount = Z.ZERO;

  @Override
  public Z next() {
    final Z bound = Z.valueOf(++mN).square();
    while (mNext.compareTo(bound) <= 0) {
      mCount = mCount.add(mNext.equals(Z.THREE) || mNext.isSquare() ? 1 : 2);
      mNext = mNorms.next();
    }
    return mCount;
  }
}
