package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087768 Minimal prime whose reversal is a multiple of n, or 0 if no such prime exists.
 * @author Sean A. Irvine
 */
public class A087768 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 3) {
      return Z.THREE;
    }
    if (mN == 11) {
      return Z.valueOf(11);
    }
    if (mN % 3 == 0 || mN % 10 == 0 || mN % 11 == 0) {
      return Z.ZERO;
    }
    long p = 1;
    while (true) {
      p = Functions.NEXT_PRIME.l(p);
      if (Functions.REVERSE.l(p) % mN == 0) {
        return Z.valueOf(p);
      }
    }
  }
}
