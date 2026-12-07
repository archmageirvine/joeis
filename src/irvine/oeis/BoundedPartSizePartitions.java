package irvine.oeis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Counts partitions whose allowed parts satisfy a value predicate and a minimum or maximum size bound.
 * @author Gregory Morse
 */
public class BoundedPartSizePartitions extends AbstractSequence {
  private final IntUnaryOperator mBound;
  private final IntPredicate mAllowed;
  private final boolean mUpper;
  private Z[] mValues = new Z[0];
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first integer to partition
   * @param bound part size bound as a function of the integer being partitioned
   * @param allowed allowed part sizes
   * @param upper whether to impose an upper (rather than lower) bound
   */
  public BoundedPartSizePartitions(final int offset, final IntUnaryOperator bound, final IntPredicate allowed, final boolean upper) {
    super(offset);
    mN = offset - 1;
    mBound = bound;
    mAllowed = allowed;
    mUpper = upper;
  }

  private void extend() {
    final int start = mValues.length;
    final int size = Math.max(16, Math.multiplyExact(2, start));
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final int[] bounds = new int[size];
    final Integer[] query = new Integer[size - start];
    for (int n = start; n < size; ++n) {
      bounds[n] = Math.max(0, Math.min(size, mBound.applyAsInt(n)));
      query[n - start] = n;
    }
    // Process nested sets of allowed parts in insertion order. Each part
    // enters the one-dimensional knapsack once per block of queries.
    final Comparator<Integer> order = Comparator.comparingInt(n -> bounds[n]);
    Arrays.sort(query, mUpper ? order : order.reversed());
    mValues = Arrays.copyOf(mValues, size);
    int part = mUpper ? 1 : size - 1;
    for (final int n : query) {
      while (part > 0 && part < size && (mUpper ? part <= bounds[n] : part >= bounds[n])) {
        if (mAllowed.test(part)) {
          for (int t = part; t < size; ++t) {
            counts[t] = counts[t].add(counts[t - part]);
          }
        }
        part += mUpper ? 1 : -1;
      }
      mValues[n] = counts[n];
    }
  }

  @Override
  public Z next() {
    if (++mN >= mValues.length) {
      while (mN >= mValues.length) {
        extend();
      }
    }
    return mValues[mN];
  }
}
