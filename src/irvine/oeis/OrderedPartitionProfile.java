package irvine.oeis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.Supplier;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Apply a statistic to each partition, ordering the partitions within each weight.
 * @author Gregory Morse
 */
public class OrderedPartitionProfile extends AbstractSequence {

  private final TreeSet<int[]> mParts;
  private final boolean mDistinct;
  private final Function<int[], Z> mStatistic;
  private int mN;

  /**
   * Construct the profile sequence.
   * @param offset first sequence index, also the first partition weight
   * @param order order of partitions of equal weight
   * @param distinct restrict to partitions with distinct parts
   * @param statistic value associated with a partition in decreasing part order
   */
  protected OrderedPartitionProfile(final int offset, final Comparator<int[]> order, final boolean distinct,
                                    final Function<int[], Z> statistic) {
    super(offset);
    mN = offset - 1;
    mParts = new TreeSet<>(order);
    mDistinct = distinct;
    mStatistic = statistic;
  }

  @Override
  public Z next() {
    if (mParts.isEmpty()) {
      ++mN;
      final Supplier<int[]> source = mDistinct ? new DistinctPartsPartition(mN)::next : new IntegerPartition(mN)::next;
      int[] p;
      while ((p = source.get()) != null) {
        mParts.add(p);
      }
    }
    return mStatistic.apply(mParts.pollFirst());
  }

  /**
   * Count necklaces on a multiset with the given multiplicities.
   * @param p multiplicities
   * @param primitive count only orbits of full period
   * @return the number of cyclic orbits
   */
  protected static Z necklaces(final int[] p, final boolean primitive) {
    return HeinzWords.necklaces(p, primitive);
  }

  /**
   * Compute the multinomial of the doubled partition.
   * @param p parts
   * @param unlabeled identify equal-size blocks
   * @return the multinomial, with any equal-block factor removed
   */
  protected static Z evenMultinomial(final int[] p, final boolean unlabeled) {
    final int[] doubled = Arrays.stream(p).map(v -> 2 * v).toArray();
    Z result = Binomial.multinomial(Arrays.stream(doubled).sum(), doubled);
    if (unlabeled) {
      int i = 0;
      while (i < p.length) {
        int j = i + 1;
        while (j < p.length && p[j] == p[i]) {
          ++j;
        }
        result = result.divide(Functions.FACTORIAL.z(j - i));
        i = j;
      }
    }
    return result;
  }
}
