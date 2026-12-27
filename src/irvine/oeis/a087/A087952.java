package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087952 Smallest prime == 1 (mod n) and &gt; n^2.
 * @author Sean A. Irvine
 */
public class A087952 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.TWO;
    }
    Z p = Functions.NEXT_PRIME.z(mN * mN);
    while (p.mod(mN) != 1) {
      p = Functions.NEXT_PRIME.z(p);
    }
    return p;
  }
}
