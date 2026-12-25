package irvine.oeis.recur;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Row lengths or sums of the table formed by counting previously seen values.
 * @author Gregory Morse
 */
public class CountInventoryRowSequence extends Sequence1 {

  private final TreeMap<Long, Long> mCounts = new TreeMap<>();
  private final TreeMap<Long, Long> mFrequencies = new TreeMap<>();
  private final boolean mSum;
  private long mTotal = 1;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param sum true for row sums, false for row lengths
   */
  public CountInventoryRowSequence(final boolean sum) {
    mSum = sum;
    mCounts.put(1L, 1L);
    mFrequencies.put(1L, 1L);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    final long result = mSum ? mTotal : mCounts.lastKey();
    // The next row contains v once for each positive index whose count is v.
    // Zero entries need not be tracked, since zero is not a column index.
    for (final Map.Entry<Long, Long> e : new TreeMap<>(mFrequencies).entrySet()) {
      final long value = e.getKey();
      final long add = e.getValue();
      final Long old = mCounts.put(value, mCounts.getOrDefault(value, 0L) + add);
      if (old != null) {
        mFrequencies.compute(old, (k, v) -> v == 1 ? null : v - 1);
      }
      mFrequencies.merge((old == null ? 0L : old) + add, 1L, Long::sum);
      mTotal += add;
    }
    return Z.valueOf(result);
  }
}
