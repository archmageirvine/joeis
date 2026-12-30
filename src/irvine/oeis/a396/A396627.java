package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005179;

/**
 * A396627 a(1) = 5; thereafter a(n+1) = least k with a(n) divisors.
 * @author Gregory Morse
 */
public class A396627 extends Sequence1 {

  private final A005179 mLeast = new A005179();

  private Z mA = null;

  @Override
  public Z next() {
    mA = mA == null ? Z.FIVE : mLeast.a(mA);
    return mA;
  }
}
