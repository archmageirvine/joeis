package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Circular-product counts with cached short rows for antidiagonal traversal.
 * @author Gregory Morse
 */
public class CircularZeroProductTable extends CircularZeroProductWords {

  private static final class ShortRow {
    private final Sequence mSequence;
    private final List<Z> mCounts = new ArrayList<>();

    ShortRow(final int length) {
      mSequence = new ShortCircularZeroProductWords(length);
    }

    Z count(final int bound) {
      while (mCounts.size() < bound) {
        mCounts.add(mSequence.next());
      }
      return mCounts.get(bound - 1);
    }
  }

  private final Map<Integer, ShortRow> mShortRows = new HashMap<>();
  private final Map<Integer, Integer> mColumnLimits = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k > 7 && n >= 3 && n <= 7) {
      return mShortRows.computeIfAbsent(n + 2, ShortRow::new).count(k);
    }
    if (k > 7 && n >= 8 && n > mColumnLimits.getOrDefault(k, 0)) {
      // Reuse a high-alphabet column on the following antidiagonal as well.
      final int limit = n + 1;
      super.matrixElement(limit, k);
      mColumnLimits.put(k, limit);
    }
    return super.matrixElement(n, k);
  }
}
