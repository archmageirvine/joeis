package irvine.oeis.a306;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorSumSieve;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.Sequence1;

/**
 * A306476 Numbers k, with sigma(k) &gt;= 3k and sigma(k) divisible by 3, that are not in A204830.
 * @author Gregory Morse
 */
public class A306476 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK_SIZE);
  private final Set<Long> mLayerable = new HashSet<>();
  private long mN = 0;

  private static boolean greedy(final Z[] divisors, final long target, final boolean tight) {
    final long[] left = {target, target, target};
    for (int i = divisors.length - 1; i >= 0; --i) {
      final long d = divisors[i].longValueExact();
      int bin = 2;
      if (tight) {
        bin = 0;
        while (bin < left.length && left[bin] < d) {
          ++bin;
        }
      }
      if (bin == left.length || left[bin] < d) {
        return false;
      }
      left[bin] -= d;
      Arrays.sort(left);
    }
    return true;
  }

  private boolean layered(final long sigma) {
    final FactorSequence fs = Jaguar.factor(mN);
    final long target = sigma / 3;
    for (final Z p : fs.toZArray()) {
      final long prime = p.longValueExact();
      final long power = p.pow(fs.getExponent(p)).longValueExact();
      if (mLayerable.contains(mN / power)) {
        // Multiply each equal-sum group by all divisors of the coprime factor.
        return true;
      }
      final long small = sigma / (power + (power - 1) / (prime - 1));
      if (target % prime > small / 3) {
        // Each group needs at least this residue from the divisors prime to p.
        return false;
      }
    }
    final Z[] d = fs.divisorsSorted();
    return greedy(d, target, false) || greedy(d, target, true) || DivisorSetPartitions.layers(mN, 3);
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN & (BLOCK_SIZE - 1));
      ++mN;
      if (k == 0) {
        mSieve.sieve(mN);
      }
      final long sigma = mSieve.sigma(k);
      if (sigma % 3 == 0 && sigma / 3 >= mN) {
        if (!layered(sigma)) {
          return Z.valueOf(mN);
        }
        mLayerable.add(mN);
      }
    }
  }
}
