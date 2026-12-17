package irvine.oeis.partition;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Partitions of n into selected divisors of n with at least one unit part.
 * @author Gregory Morse
 */
public class DivisorPartitions extends Sequence1 {

  private final IntPredicate mAllowed;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param allowed test for each nonunit divisor
   */
  protected DivisorPartitions(final IntPredicate allowed) {
    mAllowed = allowed;
  }

  /**
   * Count partitions into ones and selected other divisors.
   * @param n number to partition
   * @param modulus number whose divisors supply the part sizes
   * @param allowed test for each nonunit divisor
   * @return partition count
   */
  public static Z count(final int n, final Z modulus, final IntPredicate allowed) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ONE);
    for (final Z d : Jaguar.factor(modulus).divisors()) {
      if (d.compareTo(Z.ONE) > 0 && d.compareTo(n) <= 0) {
        final int k = d.intValueExact();
        if (allowed.test(k)) {
          for (int j = k; j <= n; ++j) {
            counts[j] = counts[j].add(counts[j - k]);
          }
        }
      }
    }
    return counts[n];
  }

  @Override
  public Z next() {
    ++mN;
    return count(mN - 1, Z.valueOf(mN), mAllowed);
  }
}
