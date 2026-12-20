package irvine.oeis.a354;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354567 a(n) is the least number k such that P(k)^n | k and P(k+1)^n | (k+1), where P(k) = A006530(k) is the largest prime dividing k, or -1 if no such k exists.
 * @author Georg Fischer
 */
public class A354567 extends LambdaSequence {

  private static final int BLOCK = 1 << 15;

  /** Construct the sequence. */
  public A354567() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final Fast primes = new Fast();
      boolean prev = false;
      for (long start = 2; ; start += BLOCK) {
        final long end = Math.addExact(start, BLOCK - 1);
        final boolean[] good = new boolean[BLOCK];
        for (long p = 2; ; p = primes.nextPrime(p)) {
          final Z power = Z.valueOf(p).pow(n);
          if (power.compareTo(end) > 0) {
            break;
          }
          final long step = power.longValueExact();
          for (long j = (step - start % step) % step; j < BLOCK; j += step) {
            // The quotient must have no prime factor exceeding p.
            if (Functions.GPF.l((start + j) / step) <= p) {
              good[(int) j] = true;
            }
          }
        }
        for (int j = 0; j < BLOCK; ++j) {
          if (prev && good[j]) {
            return Z.valueOf(start + j - 1);
          }
          prev = good[j];
        }
      }
    });
  }
}
