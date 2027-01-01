package irvine.oeis.a193;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A193990 Number of distinct prime factors &lt;= n of binomial(2*n,n).
 * @author Gregory Morse
 */
public class A193990 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      // A carry when adding n to itself in base p.
      for (long k = mN; k != 0; k /= p) {
        if (k % p > (p - 1) / 2) {
          ++count;
          break;
        }
      }
    }
    return Z.valueOf(count);
  }
}
