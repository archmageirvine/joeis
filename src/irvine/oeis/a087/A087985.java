package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087985 a(n) = prime(x) is the smallest prime such that 1+n*prime(x) is divisible by prime(x+1), or 0 if no such prime exists.
 * @author Sean A. Irvine
 */
public class A087985 extends Sequence1 {

  // After David Wasserman

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long i = 1;
    long c = 0;
    long q = 2;
    while (true) {
      final long p = q;
      q = Functions.NEXT_PRIME.l(q);
      if ((1 + mN * p) % q == 0) {
        return Z.valueOf(p);
      }
      if ((i + mN * p) * 10 > (10 * mN - 1) * q && ++c == 8) {
        return Z.ZERO;
      }
      ++i;
    }
  }
}

