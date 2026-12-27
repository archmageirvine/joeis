package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Heinz numbers of knapsack partitions with distinct sums of products or products of sums.
 * @author Gregory Morse
 */
public class HeinzKnapsackSequence extends Sequence1 {

  private final boolean mSumProduct;
  private final boolean mSpanning;
  private long mN;

  /**
   * Construct the sequence.
   * @param sumProduct sum products rather than multiplying sums
   * @param spanning use all parts rather than any submultiset
   */
  protected HeinzKnapsackSequence(final boolean sumProduct, final boolean spanning) {
    mSumProduct = sumProduct;
    mSpanning = spanning;
  }

  // A block is encoded by its Heinz number. Order the blocks to avoid permutations.
  private boolean distinct(final long n, final long min, final Z value, final Set<Z> seen) {
    if ((!mSpanning || n == 1) && !seen.add(value)) {
      return false;
    }
    if (n > 1) {
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValueExact();
        if (k >= min) {
          final int[] parts = HeinzPartitionSequence.partition(k);
          final long weight = mSumProduct ? HeinzPartitionSequence.product(parts) : HeinzPartitionSequence.sum(parts);
          if (!distinct(n / k, k, mSumProduct ? value.add(weight) : value.multiply(weight), seen)) {
            return false;
          }
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mN = Math.incrementExact(mN);
    } while (!distinct(mN, 2, mSumProduct ? Z.ZERO : Z.ONE, new HashSet<>()));
    return Z.valueOf(mN);
  }
}
