package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003418;

/**
 * A362992 a(n) = (n + 1)^(n - 1) * lcm{k + 1 : 0 &lt;= k &lt;= n}. Main diagonal of triangle A362995.
 * @author Gregory Morse
 */
public class A362992 extends Sequence0 {

  private final A003418 mLcm = new A003418();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      mLcm.next();
      return mLcm.next();
    }
    return mLcm.next().multiply(Z.valueOf(mN + 1).pow(mN - 1));
  }
}
