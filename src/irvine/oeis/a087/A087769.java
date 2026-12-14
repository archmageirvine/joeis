package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087769 Minimal prime whose reversal is a multiple of n-th prime.
 * @author Sean A. Irvine
 */
public class A087769 extends A000040 {

  @Override
  public Z next() {
    final long p = super.next().longValueExact();
    long q = 1;
    while (true) {
      q = mPrime.nextPrime(q);
      if (Functions.REVERSE.l(q) % p == 0) {
        return Z.valueOf(q);
      }
    }
  }
}
