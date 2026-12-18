package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a005.A005179;

/**
 * A071571 Smallest number whose square has exactly 2n+1 divisors.
 * @author Georg Fischer
 */
public class A071571 extends Sequence0 {

  private final A005179 mLeast = new A005179();
  private long mN = -1;

  @Override
  public Z next() {
    // Every number with an odd number of divisors is a square.
    mN += 2;
    return mLeast.a(mN).sqrt();
  }
}
