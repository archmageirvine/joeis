package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts permutations admitting a fixed positive integer power root.
 * @author Gregory Morse
 */
public class PermutationPowerSequence extends Sequence0 {

  private final int mPower;
  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param power exponent of the root
   */
  protected PermutationPowerSequence(final int power) {
    if (power < 1) {
      throw new IllegalArgumentException();
    }
    mPower = power;
  }

  private int multiplicity(final int cycle) {
    // The part of the power supported on primes dividing the cycle length.
    int k = mPower;
    int g;
    while ((g = Functions.GCD.i(k, cycle)) > 1) {
      k /= g;
    }
    return mPower / k;
  }

  private Z[] counts(final int limit) {
    Z[] counts = new Z[limit + 1];
    Arrays.fill(counts, Z.ONE); // only cycles of size 1
    for (int d = 2; d <= limit; ++d) {
      final int mult = multiplicity(d);
      if (mult > limit / d) {
        continue;
      }
      final Z[] next = counts.clone();
      Z cycles = Z.ONE;
      for (int j = 1; j <= limit / d; ++j) {
        final int s = d * j;
        // (d*j)! / (d^j*j!): multiplying in the new block except its last term.
        for (int k = s - d + 1; k < s; ++k) {
          cycles = cycles.multiply(k);
        }
        if (j % mult != 0) {
          continue;
        }
        Z choose = Z.ONE;
        for (int n = s; n <= limit; ++n) {
          next[n] = next[n].add(choose.multiply(cycles).multiply(counts[n - s]));
          choose = choose.multiply(n + 1L).divide(n + 1L - s);
        }
      }
      counts = next;
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      mCounts = counts(Math.multiplyExact(2, mN));
    }
    return mCounts[mN];
  }
}
