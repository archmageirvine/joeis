package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003418;

/**
 * A116959 a(n) is the smallest k&gt;0 for which lcm(1,...,k) is greater than k^n.
 * @author Gregory Morse
 */
public class A116959 extends Sequence1 {

  private final A003418 mLcm = new A003418();
  private long mK = 0;
  private Z mValue = mLcm.next();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (mK == 0 || mValue.compareTo(Z.valueOf(mK).pow(mN)) <= 0) {
      ++mK;
      mValue = mLcm.next();
    }
    return Z.valueOf(mK);
  }
}
