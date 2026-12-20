package irvine.oeis.a245;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A245204 The unique integer r with |r| &lt; prime(n)/2 such that E_{prime(n)-3}(1/4) == r (mod prime(n)), where E_m(x) denotes the Euler polynomial of degree m.
 * @author Gregory Morse
 */
public class A245204 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private long mP = 2;

  static long residue(final long p) {
    // Alternately sum E_n(x+1) + E_n(x) = 2*x^n over p shifts.
    // 4^(p-3)*E_(p-3)(1/4) is the alternating sum of (4k+1)^(p-3).
    long sum = 0;
    for (long k = 0; k < p; ++k) {
      final long t = LongUtils.modPow(4 * k + 1, p - 3, p);
      sum = (t - sum) % p;
    }
    final long r = Math.floorMod(16 * sum, p);
    return r > p / 2 ? r - p : r;
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    return Z.valueOf(residue(mP));
  }
}
