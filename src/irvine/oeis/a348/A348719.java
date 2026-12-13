package irvine.oeis.a348;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorSumSieve;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.DivisorMeanPartitions.Mean;
import irvine.oeis.Sequence1;

/**
 * A348719 Numbers k delivering the records in the number of partitions of divisors of k into two sets of size &gt; 1 with an integer arithmetic mean in each set.
 * @author Gregory Morse
 */
public class A348719 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK_SIZE);
  private long mN = 0;
  private Z mBest = Z.NEG_ONE;

  private static void add(final long[] dst, int to, final long[] src, int from, final int length, final int words) {
    final int end = to + length * words;
    while (to < end) {
      long carry = 0;
      for (int w = 0; w < words; ++w) {
        final long a = dst[to];
        final long b = src[from++];
        final long s = a + b;
        final long t = s + carry;
        dst[to++] = t;
        carry = ((a & b | (a | b) & ~s) >>> 63) | (t == 0 ? carry : 0);
      }
    }
  }

  private static Z modular(final long[] values, final int size, final int modulus, final int target) {
    final int words = (Binomial.binomial(values.length, size).bitLength() + Long.SIZE - 1) / Long.SIZE;
    final long[][] counts = new long[size + 1][Math.multiplyExact(modulus, words)];
    counts[0][0] = 1;
    for (int i = 0; i < values.length; ++i) {
      final int shift = (int) (values[i] % modulus);
      final int first = modulus - shift;
      for (int j = Math.min(i + 1, size); j > 0; --j) {
        add(counts[j], shift * words, counts[j - 1], 0, first, words);
        add(counts[j], 0, counts[j - 1], first * words, shift, words);
      }
    }
    Z result = Z.ZERO;
    for (int w = words - 1; w >= 0; --w) {
      final long x = counts[size][target * words + w];
      result = result.shiftLeft(Long.SIZE).add(Z.valueOf(x >>> 1).multiply2()).add(x & 1);
    }
    return result;
  }

  static Z count(final long[] values, final long sum, final boolean upper) {
    final int n = values.length;
    Z score = Z.ZERO;
    for (int k = 2; 2 * k <= n; ++k) {
      final int other = n - k;
      final int gcd = Functions.GCD.i(k, other);
      if (sum % gcd == 0) {
        final int mod = upper ? other : Math.multiplyExact(k / gcd, other);
        int target = (int) (sum % other);
        if (!upper) {
          while (target % k != 0) {
            target += other;
          }
        }
        final Z term = modular(values, k, mod, target);
        score = score.add(k == other ? term.divide2() : term);
      }
    }
    return score;
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN & (BLOCK_SIZE - 1));
      ++mN;
      if (k == 0) {
        mSieve.sieve(mN);
      }
      final long divisors = mSieve.tau(k);
      // Choosing the block containing 1 bounds the number of unordered splits.
      if (divisors < mBest.bitLength()) {
        continue;
      }
      final Z count;
      if (divisors < 40) {
        count = DivisorMeanPartitions.bisections(mN, Mean.ARITHMETIC);
      } else {
        final long[] values = ZUtils.toLong(Jaguar.factor(mN).divisorsSorted());
        final long sigma = mSieve.sigma(k);
        // Imposing just one of the two divisibilities can only add subsets.
        if (count(values, sigma, true).compareTo(mBest) <= 0) {
          continue;
        }
        count = count(values, sigma, false);
      }
      if (count.compareTo(mBest) > 0) {
        mBest = count;
        return Z.valueOf(mN);
      }
    }
  }
}
