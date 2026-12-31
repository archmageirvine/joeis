package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403978 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A403978 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long t = Functions.ARD.l(++mN);
    for (long k = 1; k <= mN / 2; ++k) {
      if (Functions.ARD.l(k) + Functions.ARD.l(mN - k) == t) {
        return Z.valueOf(k);
      }
    }
    return Z.NEG_ONE;
  }
}

