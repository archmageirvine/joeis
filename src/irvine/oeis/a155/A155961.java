package irvine.oeis.a155;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A155961 Numbers whose square can be expressed as the sum of two positive cubes in at least 3 ways.
 * @author Georg Fischer
 */
public class A155961 extends Sequence1 {

  private static final int[] PRIMES = {5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};
  private final TreeSet<Long> mHits = new TreeSet<>();
  private long mLimit = 1;

  // For each prime, sieve 64 successive choices of w at a time. The
  // multiplier k matters only through its quadratic character. When
  // p divides the squarefree k, the other factor must vanish modulo p.
  private static final class Sieve {
    private final int mP;
    private final int[] mType;
    private final long[][][] mMask;

    private Sieve(final int p) {
      mP = p;
      mType = new int[p];
      for (int i = 1; i < p; ++i) {
        mType[i * i % p] = 1;
      }
      mType[0] = 2;
      mMask = new long[3][p][p];
      for (int s = 0; s < p; ++s) {
        for (int j = 0; j < p; ++j) {
          for (int bit = 0; bit < Long.SIZE; ++bit) {
            final int w = (j * Long.SIZE + bit + 1) % p;
            final int r = (s * s - 3 * w * (s - w)) % p;
            if (r == 0) {
              for (final long[][] table : mMask) {
                table[s][j] |= 1L << bit;
              }
            } else {
              mMask[mType[r]][s][j] |= 1L << bit;
            }
          }
        }
      }
    }

    private long[] masks(final int k, final int s) {
      return mMask[mType[k % mP]][s % mP];
    }
  }

  private void scan(final Map<Long, Integer> counts, final Sieve[] sieves, final long[][] masks, final int k, final int h, final int t, final int s) {
    for (int i = 0; i < sieves.length; ++i) {
      masks[i] = sieves[i].masks(k, s);
    }
    for (int j = 0; j * Long.SIZE < s / 2; ++j) {
      long bits = -1;
      for (final long[] mask : masks) {
        bits &= mask[j % mask.length];
        if (bits == 0) {
          break;
        }
      }
      while (bits != 0) {
        final long w = (long) j * Long.SIZE + Long.numberOfTrailingZeros(bits) + 1;
        if (w > s / 2) {
          break;
        }
        final long n = k * ((long) s * s - 3 * w * (s - w));
        final long v = (long) Math.sqrt(n);
        if (v * v == n) {
          final long z = h * (long) t * v;
          if (z > mLimit / 10 && z <= mLimit && counts.merge(z, 1, Integer::sum) == 3) {
            mHits.add(z);
          }
        }
        bits &= bits - 1;
      }
    }
  }

  private void search() {
    mLimit = Math.multiplyExact(mLimit, 10);
    // (x+y)^3 <= 4*z^2. Write x+y = k*t^2 with k squarefree.
    final int max = Z.valueOf(mLimit).square().multiply(4).root(3).intValueExact();
    final boolean[] skip = new boolean[max + 1];
    // No prime p = 2 mod 3 divides k: x^2-xy+y^2 has even valuation
    // there, since it vanishes mod p only if both x and y vanish.
    for (int p = 2; p <= max; ++p) {
      if (!skip[p]) {
        final long step = p % 3 == 2 ? p : (long) p * p;
        for (long j = step; j <= max; j += step) {
          skip[(int) j] = true;
        }
      }
    }
    final Map<Long, Integer> counts = new HashMap<>();
    final Sieve[] sieves = Arrays.stream(PRIMES).mapToObj(Sieve::new).toArray(Sieve[]::new);
    final long[][] masks = new long[sieves.length][];
    for (int k = 1; k <= max; ++k) {
      if (!skip[k]) {
        // k divides x^2-xy+y^2 and x+y, hence h = k/gcd(k,3)
        // divides both x and y. Set x = h*w and y = h*(s-w).
        final int h = k % 3 == 0 ? k / 3 : k;
        for (int t = 1; t * t <= max / k; ++t) {
          final int s = k / h * t * t;
          // h is squarefree and must divide s^2-3*w*(s-w).
          if (s >= 2 && h <= (long) s * s) {
            scan(counts, sieves, masks, k, h, t, s);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mHits.isEmpty()) {
      search();
    }
    return Z.valueOf(mHits.pollFirst());
  }
}
