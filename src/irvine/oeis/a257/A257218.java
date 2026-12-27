package irvine.oeis.a257;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A257218 Lexicographically earliest sequence of distinct positive integers such that gcd(a(n), a(n-1)) takes no value more than twice.
 * @author Gregory Morse
 */
public class A257218 extends Sequence1 {

  // The low two bits count appearances as a gcd; bit 2 marks used terms.
  private final byte[] mSmall = new byte[1 << 22];
  private final Map<Long, Integer> mLarge = new HashMap<>();
  private long[] mDivisors = new long[32];
  private long mLast = 0;
  private long mGcd;

  private int state(final long n) {
    return n < mSmall.length ? mSmall[(int) n] : mLarge.getOrDefault(n, 0);
  }

  private void mark(final long n, final int flag) {
    if (n < mSmall.length) {
      mSmall[(int) n] += flag;
    } else {
      mLarge.merge(n, flag, Integer::sum);
    }
  }

  private int divisors(final long value) {
    long n = value;
    mDivisors[0] = 1;
    int count = 1;
    for (long p = 2; n > 1; p += p == 2 ? 1 : 2) {
      if (p > n / p) {
        p = n;
      }
      final int len = count;
      while (n % p == 0) {
        n /= p;
        if (count + len > mDivisors.length) {
          mDivisors = Arrays.copyOf(mDivisors, 2 * mDivisors.length);
        }
        for (int j = 0; j < len; ++j) {
          mDivisors[count] = p * mDivisors[count - len];
          ++count;
        }
      }
    }
    return count;
  }

  /** @return gcd with the previous term */
  public long gcd() {
    return mGcd;
  }

  @Override
  public Z next() {
    if (mLast == 0) {
      mLast = 1;
    } else {
      long best = Long.MAX_VALUE;
      for (int i = divisors(mLast) - 1; i >= 0; --i) {
        final long d = mDivisors[i];
        if ((state(d) & 2) == 0) {
          // Find the least unused candidate with gcd exactly d.
          for (long k = d; k < best; k = Math.addExact(k, d)) {
            if ((state(k) & 4) == 0 && Functions.GCD.l(k, mLast) == d) {
              best = k;
              mGcd = d;
              break;
            }
          }
        }
      }
      if (best == Long.MAX_VALUE) {
        throw new ArithmeticException();
      }
      mark(mGcd, 1);
      mLast = best;
    }
    mark(mLast, 4);
    return Z.valueOf(mLast);
  }
}
