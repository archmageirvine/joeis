package irvine.oeis.a082;

import irvine.math.z.Z;

/**
 * A082610 Cubes pertaining to A082609. a(n) = A082609(n)*A082609(n+1)- 1.
 * @author Gregory Morse
 */
public class A082610 extends A082609 {

  private Z mPrev = super.next();

  @Override
  public Z next() {
    final Z a = mPrev;
    mPrev = super.next();
    return a.multiply(mPrev).subtract(1);
  }
}
