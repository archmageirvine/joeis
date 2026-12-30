package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a246.A246655;

/**
 * A289271 A bijective binary representation of the prime factorization of a number, shown in decimal (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A289271 extends Sequence1 {

  private final DirectSequence mPowers = DirectSequence.forceCreate(1, new A246655());
  private long mN = 0;

  @Override
  public Z next() {
    long n = ++mN;
    Z res = Z.ZERO;
    int bit = 0;
    for (int i = 1; n > 1; ++i) {
      final long q = mPowers.a(i).longValueExact();
      // Ignore powers of primes already selected.
      if (Functions.GCD.l(q, mN / n) == 1) {
        if (n % q == 0 && Functions.GCD.l(q, n / q) == 1) {
          res = res.setBit(bit);
          n /= q;
        }
        ++bit;
      }
    }
    return res;
  }
}
