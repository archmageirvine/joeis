package irvine.oeis.a276;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A276116 Least k such that A001222(k*n) = A001222(k*n+1), or -1 if no such k exists.
 * @author Gregory Morse
 */
public class A276116 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  // If at least r factors remain, the least one cannot exceed the r-th root.
  private boolean atLeast(long m, int r) {
    for (long p = 2; r > 1; p = mPrime.nextPrime(p)) {
      long bound = m;
      for (int j = 0; j < r; ++j) {
        bound /= p;
        if (bound == 0) {
          return false;
        }
      }
      while (m % p == 0) {
        m /= p;
        if (--r == 1) {
          break;
        }
      }
    }
    return m > 1;
  }

  @Override
  public Z next() {
    // As in the PARI search, termination assumes a solution exists.
    final int count = Functions.BIG_OMEGA.i(++mN);
    for (long k = 1; ; ++k) {
      final long m = Math.addExact(Math.multiplyExact(k, mN), 1);
      if (atLeast(m, count + (k == 1 ? 0 : 1)) && Functions.BIG_OMEGA.i(m) == count + Functions.BIG_OMEGA.i(k)) {
        return Z.valueOf(k);
      }
    }
  }
}
