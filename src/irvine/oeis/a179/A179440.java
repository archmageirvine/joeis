package irvine.oeis.a179;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A179440 The smallest magic constant of pan-diagonal magic squares which consist of distinct prime numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A179440 extends LambdaSequence {

  // Upper-bound certificates from OEIS A179440, EXAMPLE:
  // Radko Nachev (order 6) and Jarek Wroblewski (order 7).
  private static final int[] SIX = {
    3, 5, 89, 137, 67, 149,
    127, 163, 7, 29, 11, 113,
    31, 23, 167, 59, 157, 13,
    107, 97, 43, 53, 131, 19,
    73, 79, 41, 71, 47, 139,
    109, 83, 103, 101, 37, 17
  };
  private static final int[] SEVEN = {
    3, 7, 173, 223, 17, 197, 113,
    181, 211, 11, 79, 131, 23, 97,
    43, 41, 149, 89, 137, 191, 83,
    233, 103, 107, 73, 127, 31, 59,
    29, 167, 101, 19, 199, 67, 151,
    5, 47, 139, 179, 109, 61, 193,
    239, 157, 53, 71, 13, 163, 37
  };

  private static boolean lines(final int[] a, final int n, final int sum, final int modulus) {
    for (int i = 0; i < n; ++i) {
      int row = 0;
      int col = 0;
      int up = 0;
      int down = 0;
      for (int j = 0; j < n; ++j) {
        row += a[n * i + j];
        col += a[n * j + i];
        up += a[n * j + (i + n - j) % n];
        down += a[n * j + (i + j) % n];
      }
      if ((row - sum) % modulus != 0 || (col - sum) % modulus != 0 || (up - sum) % modulus != 0 || (down - sum) % modulus != 0) {
        return false;
      }
    }
    return true;
  }

  private static boolean distinct(final int[] a, final boolean[] prime) {
    for (int i = 0; i < a.length; ++i) {
      if (a[i] < 3 || a[i] >= prime.length || !prime[a[i]]) {
        return false;
      }
      for (int j = 0; j < i; ++j) {
        if (a[j] == a[i]) {
          return false;
        }
      }
    }
    return true;
  }

  // In the toroidal Fourier expansion only nonconstant modes (r,s)
  // with r,s nonzero and r != +/-s survive. At order 4 one frequency
  // is 2 and the other odd. Thus each adjacent 2-by-2 block sums to
  // the constant and opposite entries two steps apart sum to half.
  private static int four(final boolean[] prime) {
    final int[] a = new int[16];
    for (int s = 4; s < prime.length; s += 4) {
      for (a[0] = 3; 4 * a[0] < s; a[0] += 2) {
        for (a[1] = a[0] + 2; 2 * a[1] < s; a[1] += 2) {
          for (a[2] = a[0] + 2; 2 * a[2] < s; a[2] += 2) {
            a[3] = s - a[0] - a[1] - a[2];
            if (a[3] <= a[0] || 2 * a[3] >= s || !prime[a[0]] || !prime[a[1]] || !prime[a[2]] || !prime[a[3]]) {
              continue;
            }
            for (a[4] = a[0] + 2; 2 * a[4] < s; a[4] += 2) {
              for (int j = 1; j < 4; ++j) {
                a[4 + j] = s - a[j - 1] - a[j] - a[3 + j];
              }
              for (int j = 0; j < 8; ++j) {
                a[8 + (j ^ 2)] = s / 2 - a[j];
              }
              if (distinct(a, prime) && lines(a, 4, s, Integer.MAX_VALUE)) {
                return s;
              }
            }
          }
        }
      }
    }
    return 0;
  }

  // At order 5 the surviving modes lie on r = +/-2s. Hence the
  // entries are p + u[i+2j] + v[i-2j] with indices modulo 5.
  // This realizes every sum of two five-element sets, so sort each
  // set, normalize its minimum to zero, and try the offsets in turn.
  private static final class Five {

    private final boolean[] mPrime;
    private final boolean[] mUsed;
    private final int[] mU = new int[5];
    private int mBest;

    private Five(final boolean[] prime) {
      mPrime = prime;
      mUsed = new boolean[prime.length];
      mBest = prime.length;
    }

    private void extend(final int p, final int k, final int lo, final int sum) {
      if (k == 9) {
        mBest = sum;
        return;
      }
      final int len = k < 5 ? 1 : 5;
      for (int d = lo; sum + d * (k < 5 ? 5 - k : 9 - k) < mBest; d += 2) {
        int i = 0;
        while (i < len && mPrime[p + d + mU[i]] && !mUsed[p + d + mU[i]]) {
          mUsed[p + d + mU[i++]] = true;
        }
        if (i == len) {
          if (k < 5) {
            mU[k] = d;
          }
          extend(p, k + 1, k == 4 ? mU[1] + 2 : d + 2, sum + d);
        }
        while (i > 0) {
          mUsed[p + d + mU[--i]] = false;
        }
      }
    }

    private int minimum() {
      for (int p = 3; 5 * p < mBest; p += 2) {
        if (mPrime[p]) {
          extend(p, 1, 2, 5 * p);
        }
      }
      return mBest == mPrime.length ? 0 : mBest;
    }
  }

  // Test all residues modulo 3 consistent with the number of primes
  // congruent to 1. Translate the unique multiple of 3 to the origin.
  private static boolean residues(final int[] a, final int block, final int ones, final int sum) {
    if (block == 9) {
      if (ones != 0 || !lines(a, 6, sum, 3)) {
        return false;
      }
      // The four parity classes have equal sums by the lines of
      // constant row parity, column parity and diagonal parity.
      for (int r = 0; r < 2; ++r) {
        for (int c = 0; c < 2; ++c) {
          int total = 0;
          for (int i = r; i < 6; i += 2) {
            for (int j = c; j < 6; j += 2) {
              total += a[6 * i + j];
            }
          }
          if (total % 3 != 0) {
            return false;
          }
        }
      }
      return true;
    }
    final int first = 6 * (block / 3) + block % 3;
    for (int mask = 0; mask < 16; mask += block == 0 ? 2 : 1) {
      final int count = Integer.bitCount(mask);
      if (count <= ones && (2 * count - (block == 0 ? 3 : 4) - 2 * sum / 3) % 3 == 0) {
        for (int i = 0; i < 4; ++i) {
          final int pos = first + 18 * (i / 2) + 3 * (i % 2);
          a[pos] = pos == 0 ? 0 : (mask & (1 << i)) == 0 ? -1 : 1;
        }
        if (residues(a, block + 1, ones - count, sum)) {
          return true;
        }
      }
    }
    return false;
  }

  private static int certify(final int n, final int[] witness, final boolean[] prime) {
    final int bound = Arrays.stream(witness, 0, n).sum();
    if (!distinct(witness, prime) || !lines(witness, n, bound, Integer.MAX_VALUE)) {
      throw new IllegalStateException("invalid upper bound");
    }
    // Subset sums of n^2 distinct odd primes below n * bound. Bit k
    // records the possibility of k primes congruent to 1 modulo 3.
    final int cells = n * n;
    final int limit = n * bound;
    final long[][] ways = new long[cells + 1][limit];
    ways[0][0] = 1;
    int least = 0;
    int count = 0;
    for (int p = 3; p < limit; p += 2) {
      if (prime[p]) {
        if (++count < cells) {
          least += p;
        } else if (p + least >= limit) {
          break;
        }
        for (int k = Math.min(count, cells); k > 0; --k) {
          for (int s = p; s < limit; ++s) {
            ways[k][s] |= ways[k - 1][s - p] << (p % 3 == 1 ? 1 : 0);
          }
        }
      }
    }
    for (int s = n % 2; s < bound; s += 2) {
      if (ways[cells][n * s] != 0) {
        // At order 6, group the cells by both coordinates modulo 3.
        // Each line of three blocks totals 2s. Adding the four lines
        // through a block gives 6s plus three copies of the block.
        // Also each parity class has odd sum 3s/2.
        if (n != 6 || minimumWithoutThree(prime, cells) <= n * s) {
          throw new UnsupportedOperationException("unresolved smaller prime set");
        }
        if (s % 3 == 0 && s % 4 == 2) {
          for (long bits = ways[cells][n * s]; bits != 0; bits &= bits - 1) {
            if (residues(new int[36], 0, Long.numberOfTrailingZeros(bits), s)) {
              throw new UnsupportedOperationException("unresolved smaller sum");
            }
          }
        }
      }
    }
    return bound;
  }

  private static int minimumWithoutThree(final boolean[] prime, final int cells) {
    int count = 0;
    int total = 0;
    for (int p = 5; count < cells; p += 2) {
      if (prime[p]) {
        ++count;
        total += p;
      }
    }
    return total;
  }

  private static Z compute(final long n) {
    if (n < 4 || n > 7) {
      throw new UnsupportedOperationException("no further terms known");
    }
    // The prime 2 is excluded: its row would have different parity.
    final Fast tester = new Fast();
    final int[] witness = n == 6 ? SIX : SEVEN;
    for (int limit = n >= 6 ? 1 + (int) n * Arrays.stream(witness, 0, (int) n).sum() : 128; ; limit *= 2) {
      final boolean[] prime = new boolean[limit];
      for (int p = 3; p < limit; p += 2) {
        prime[p] = tester.isPrime(p);
      }
      if (n >= 6) {
        return Z.valueOf(certify((int) n, witness, prime));
      } else {
        final int result = n == 4 ? four(prime) : new Five(prime).minimum();
        if (result != 0) {
          return Z.valueOf(result);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A179440() {
    super(4, A179440::compute);
  }
}
