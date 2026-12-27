package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Counts sums of nonempty consecutive runs in an increasing positive sequence.
 * @author Gregory Morse
 */
public class ConsecutiveSupportSums extends AbstractSequence {

  private final Supplier<Sequence> mSource;
  private int[] mCounts = new int[1];
  private int mN;

  /**
   * Choose the sequence of summands.
   * @param offset first sequence index
   * @param source factory for the positive increasing sequence
   */
  protected ConsecutiveSupportSums(final int offset, final Supplier<Sequence> source) {
    super(offset);
    mN = offset - 1;
    mSource = source;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      final int size = 2 * mCounts.length;
      final List<Integer> values = new ArrayList<>();
      final Sequence seq = mSource.get();
      Z next;
      while ((next = seq.next()) != null && next.compareTo(size) < 0) {
        values.add(next.intValueExact());
      }
      final int[] counts = new int[size];
      for (int i = 0; i < values.size(); ++i) {
        long sum = 0;
        for (int j = i; j < values.size() && (sum += values.get(j)) < size; ++j) {
          ++counts[(int) sum];
        }
      }
      mCounts = counts;
    }
    return Z.valueOf(mCounts[mN]);
  }
}
