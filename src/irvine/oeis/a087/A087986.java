package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087986 a(n) is the smallest prime p such that 1 + 2^n*p is divisible by the following prime, or 0 if no such prime exists.
 * @author Sean A. Irvine
 */
public class A087986 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    final Z m = Z.ONE.shiftLeft(mN);
    long q = 2;
    while (true) {
      final long p = q;
      q = Functions.NEXT_PRIME.l(q);
      if (m.multiply(p).add(1).mod(q) == 0) {
        return Z.valueOf(p);
      }
    }
  }
}

