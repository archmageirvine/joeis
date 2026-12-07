package irvine.oeis.a402;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402413 Number of 3-element subsets {x,y,z} of the integers mod 4n such that the nine residues x, y, z, x+2n, y+2n, z+2n, s-2x+2n, s-2y+2n, s-2z+2n (taken mod 4n in the range 0..4n-1), where s = x+y+z, are all primes.
 * @author Sean A. Irvine
 */
public class A402413 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  @Override
  public Z next() {
    final long m = 4 * ++mN;
    final long n2 = 2 * mN;
    long cnt = 0;
    for (long x = 2; x < m; x = mPrime.nextPrime(x)) {
      if (mPrime.isPrime((x + n2) % m)) {
        for (long y = mPrime.nextPrime(x); y < m; y = mPrime.nextPrime(y)) {
          if (mPrime.isPrime((y + n2) % m)) {
            for (long z = mPrime.nextPrime(y); z < m; z = mPrime.nextPrime(z)) {
              if (mPrime.isPrime((z + n2) % m)) {
                final long s = x + y + z;
                if (mPrime.isPrime((s - 2 * x + n2 + 2 * m) % m)
                  && mPrime.isPrime((s - 2 * y + n2 + 2 * m) % m)
                  && mPrime.isPrime((s - 2 * z + n2 + 2 * m) % m)) {
                  ++cnt;
                }
              }
            }
          }
        }
      }
    }
    return Z.valueOf(cnt);
  }
}
