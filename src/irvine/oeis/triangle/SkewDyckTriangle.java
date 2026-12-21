package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Distributions of statistics on skew Dyck paths. The steps U and L
 * may not be adjacent in either order.
 * @author Gregory Morse
 */
public class SkewDyckTriangle extends LambdaTable {

  /** Update a statistic from the new height, trailing steps and previous value. */
  @FunctionalInterface
  protected interface Statistic {
    /**
     * Update the statistic.
     * @param height new height
     * @param word suffix including the new step
     * @param k old statistic
     * @return new statistic
     */
    int update(int height, String word, int k);
  }

  private final int mMemory;
  private final Statistic mStatistic;
  private final List<List<Z>> mRows = new ArrayList<>();
  private Map<Pair<Integer, String>, List<Z>> mLayer = Collections.singletonMap(new Pair<>(0, ""), Collections.singletonList(Z.ONE));

  private SkewDyckTriangle(final int offset, final int firstRow, final int first, final IntUnaryOperator last, final int memory, final Statistic statistic) {
    super(offset, firstRow, n -> new Integer[] {first, last.applyAsInt(n)}, null);
    mMemory = memory;
    mStatistic = statistic;
    mRows.add(Collections.singletonList(Z.ONE));
    mLambda = this::count;
  }

  /**
   * Construct the distribution.
   * @param offset first row and offset
   * @param first first column
   * @param last last column
   * @param memory number of previous steps to retain
   * @param statistic statistic update
   */
  protected SkewDyckTriangle(final int offset, final int first, final IntUnaryOperator last, final int memory, final Statistic statistic) {
    this(offset, offset, first, last, memory, statistic);
  }

  /**
   * Count overlapping occurrences of a word.
   * @param offset sequence offset
   * @param firstRow initial semilength
   * @param last last column
   * @param pattern step pattern
   */
  protected SkewDyckTriangle(final int offset, final int firstRow, final IntUnaryOperator last, final String pattern) {
    this(offset, firstRow, 0, last, Math.max(1, pattern.length() - 1), (h, w, k) -> w.endsWith(pattern) ? k + 1 : k);
  }

  private static void add(final List<Z> counts, final int k, final Z value) {
    while (counts.size() <= k) {
      counts.add(Z.ZERO);
    }
    counts.set(k, counts.get(k).add(value));
  }

  private static final char[] STEPS = {'U', 'D', 'L'};

  private void advance() {
    final Map<Pair<Integer, String>, List<Z>> next = new HashMap<>();
    for (final Map.Entry<Pair<Integer, String>, List<Z>> entry : mLayer.entrySet()) {
      final String suffix = entry.getKey().right();
      for (final char step : STEPS) {
        final int h = entry.getKey().left() + (step == 'U' ? 1 : -1);
        if (h >= 0 && !(step == 'U' && suffix.endsWith("L")) && !(step == 'L' && suffix.endsWith("U"))) {
          final String word = suffix + step;
          final String tail = word.substring(Math.max(0, word.length() - mMemory));
          final List<Z> counts = next.computeIfAbsent(new Pair<>(h, tail), key -> new ArrayList<>());
          final List<Z> old = entry.getValue();
          for (int k = 0; k < old.size(); ++k) {
            if (!old.get(k).isZero()) {
              add(counts, mStatistic.update(h, word, k), old.get(k));
            }
          }
        }
      }
    }
    mLayer = next;
  }

  private Z count(final int n, final int k) {
    while (mRows.size() <= n) {
      advance();
      advance();
      final List<Z> row = new ArrayList<>();
      for (final Map.Entry<Pair<Integer, String>, List<Z>> entry : mLayer.entrySet()) {
        if (entry.getKey().left() == 0) {
          final List<Z> counts = entry.getValue();
          for (int j = 0; j < counts.size(); ++j) {
            add(row, j, counts.get(j));
          }
        }
      }
      mRows.add(row);
    }
    final List<Z> row = mRows.get(n);
    return k < row.size() ? row.get(k) : Z.ZERO;
  }
}
