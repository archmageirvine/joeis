package irvine.oeis.base;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Rearrangements of maximal run lengths in a binary expansion.
 * @author Gregory Morse
 */
public class BinaryRunPermutationSequence extends RunsBaseSequence {

  /** Type of rearrangement or statistic. */
  protected enum Mode { COUNT, TABLE, LEAST, GREATEST, REVERSE_RANKS, EXCHANGE, KEEP_ONES, KEEP_ZEROS }

  private final Mode mMode;
  private Z mIndex;
  private Z mRank = Z.ZERO;
  private Z mTotal = Z.ZERO;
  private int[] mRow;

  /**
   * Construct the selected run transformation.
   * @param offset first sequence index
   * @param mode type of rearrangement or statistic
   */
  protected BinaryRunPermutationSequence(final int offset, final Mode mode) {
    super(offset);
    mIndex = Z.valueOf(offset - 1L);
    mMode = mode;
  }

  private static TreeMap<Integer, Integer> multiset(final int[] runs) {
    final TreeMap<Integer, Integer> counts = new TreeMap<>();
    for (final int k : runs) {
      counts.merge(k, 1, Integer::sum);
    }
    return counts;
  }

  private static Z count(final int[] runs) {
    Z result = Functions.FACTORIAL.z(runs.length);
    for (final int n : multiset(runs).values()) {
      result = result.divide(Functions.FACTORIAL.z(n));
    }
    return result;
  }

  private static Z encode(final int[] runs) {
    Z word = Z.ZERO;
    for (int j = 0; j < runs.length; ++j) {
      word = word.shiftLeft(runs[j]);
      if ((j & 1) == 0) {
        word = word.add(Z.ONE.shiftLeft(runs[j]).subtract(1));
      }
    }
    return word;
  }

  private static Z atRank(final int[] runs, final Z index, final Z count) {
    final TreeMap<Integer, Integer> available = multiset(runs);
    final int[] order = new int[runs.length];
    Z rank = index;
    Z total = count;
    for (int j = 0; j < runs.length; ++j) {
      // Shorter one runs and longer zero runs come first numerically.
      final Map<Integer, Integer> options = (j & 1) == 0 ? available : available.descendingMap();
      for (final Map.Entry<Integer, Integer> entry : options.entrySet()) {
        final Z block = total.multiply(entry.getValue()).divide(runs.length - j);
        if (rank.compareTo(block) < 0) {
          order[j] = entry.getKey();
          total = block;
          break;
        }
        rank = rank.subtract(block);
      }
      available.compute(order[j], (k, v) -> v == 1 ? null : v - 1);
    }
    return encode(order);
  }

  private Z table() {
    if (mRank.equals(mTotal)) {
      mIndex = mIndex.add(1);
      mRow = getRunLengths(mIndex, 2);
      mRank = Z.ZERO;
      mTotal = count(mRow);
    }
    final Z result = mIndex.isZero() ? Z.ZERO : atRank(mRow, mRank, mTotal);
    mRank = mRank.add(1);
    return result;
  }

  @Override
  public Z next() {
    if (mMode == Mode.TABLE) {
      return table();
    }
    mIndex = mIndex.add(1);
    final int[] runs = getRunLengths(mIndex, 2);
    if (mIndex.isZero()) {
      return mMode == Mode.COUNT ? Z.ONE : Z.ZERO;
    }
    switch (mMode) {
      case COUNT:
        return count(runs);
      case LEAST:
        return atRank(runs, Z.ZERO, count(runs));
      case GREATEST:
        final Z total = count(runs);
        return atRank(runs, total.subtract(1), total);
      case REVERSE_RANKS:
        final int[] sorted = Arrays.stream(runs).distinct().sorted().toArray();
        for (int j = 0; j < runs.length; ++j) {
          runs[j] = sorted[sorted.length - 1 - Arrays.binarySearch(sorted, runs[j])];
        }
        return encode(runs);
      case EXCHANGE:
        for (int j = 1; j < runs.length; j += 2) {
          final int t = runs[j - 1];
          runs[j - 1] = runs[j];
          runs[j] = t;
        }
        return encode(runs);
      default:
        final int start = mMode == Mode.KEEP_ONES ? 0 : 1;
        final int[] kept = new int[(runs.length + 1 - start) / 2];
        for (int j = 0; j < kept.length; ++j) {
          kept[j] = runs[2 * j + start];
        }
        return encode(kept);
    }
  }
}
