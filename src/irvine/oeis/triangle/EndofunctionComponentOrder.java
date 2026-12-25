package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001865;

/**
 * Distribution of a ranked component size in labelled endofunctions.
 * @author Gregory Morse
 */
public class EndofunctionComponentOrder extends Sequence0 {

  private final int mRank;
  private final boolean mLargest;
  private final Map<Integer, ArrayList<Z[]>> mCounts = new HashMap<>();
  private final ArrayList<Z[]> mPointedWeights = new ArrayList<>();
  private final ArrayList<Z> mConnected = new ArrayList<>();
  private final A001865 mConnectedFunctions = new A001865();
  private int mN = 0;
  private int mK = -1;

  /**
   * Choose the rank and the ordering, using zero if that component is absent.
   * @param rank component rank starting at 1
   * @param largest order from largest to smallest if true
   */
  protected EndofunctionComponentOrder(final int rank, final boolean largest) {
    mRank = rank;
    mLargest = largest;
    mConnected.add(Z.ZERO);
  }

  private Z[] weights(final int n) {
    while (mPointedWeights.size() <= n) {
      final int row = mPointedWeights.size();
      if (row > 0) {
        mConnected.add(mConnectedFunctions.next());
      }
      final Z[] w = new Z[row + 1];
      for (int k = 1; k <= row; ++k) {
        w[k] = Binomial.binomial(row - 1, k - 1).multiply(mConnected.get(k));
      }
      mPointedWeights.add(w);
    }
    return mPointedWeights.get(n);
  }

  private ArrayList<Z[]> initialRow() {
    final ArrayList<Z[]> rows = new ArrayList<>();
    final Z[] empty = new Z[mRank];
    Arrays.fill(empty, Z.ONE);
    rows.add(empty);
    return rows;
  }

  private Z atMost(final int n, final int threshold) {
    final ArrayList<Z[]> rows = mCounts.computeIfAbsent(threshold, k -> initialRow());
    while (rows.size() <= n) {
      final int row = rows.size();
      final Z[] w = weights(row);
      final Z[] counts = new Z[mRank];
      Arrays.fill(counts, Z.ZERO);
      // Remove the connected component containing one distinguished label.
      for (int size = 1; size <= row; ++size) {
        final boolean marked = mLargest ? size > threshold : size < threshold;
        final int used = marked ? 1 : 0;
        final Z[] rest = rows.get(row - size);
        for (int allowance = used; allowance < mRank; ++allowance) {
          if (!rest[allowance - used].isZero()) {
            counts[allowance] = counts[allowance].add(w[size].multiply(rest[allowance - used]));
          }
        }
      }
      rows.add(counts);
    }
    return rows.get(n)[mRank - 1];
  }

  private int lastColumn(final int n) {
    return mLargest ? n / mRank : Math.max(0, n - mRank + 1);
  }

  @Override
  public Z next() {
    if (++mK > lastColumn(mN)) {
      ++mN;
      mK = 0;
    }
    if (mLargest) {
      return mK == 0 ? atMost(mN, 0) : atMost(mN, mK).subtract(atMost(mN, mK - 1));
    }
    // At column zero count endofunctions with fewer than rank components.
    return mK == 0 ? atMost(mN, Integer.MAX_VALUE) : atMost(mN, mK).subtract(atMost(mN, mK + 1));
  }
}
