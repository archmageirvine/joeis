package irvine.oeis.a093;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A093432 a(n) = lcm_{k=1..n} (lcm(n,n-1,...,n-k+2,n-k+1)/lcm(1,2,...,k)).
 * @author Gregory Morse
 */
public class A093432 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z res = Z.ONE;
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      long best = 1;
      for (long q = p; q <= mN; q *= p) {
        // The shortest interval ending at n containing a multiple of q has length n mod q + 1.
        long factor = q;
        for (long k = mN % q + 1; k >= p; k /= p) {
          factor /= p;
        }
        best = Math.max(best, factor);
      }
      res = res.multiply(best);
    }
    return res;
  }
}
