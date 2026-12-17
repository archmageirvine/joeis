package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087779 a(n) = prime(x) is the smallest prime such that 1+(2^(12n+9))*prime(x) is divisible by prime(x+1).
 * @author Sean A. Irvine
 */
public class A087779 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final Z m = Z.ONE.shiftLeft(++mN * 12 + 9);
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
