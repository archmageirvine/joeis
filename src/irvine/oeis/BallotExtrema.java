package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Ballot sequences counted by step statistics.
 * @author Gregory Morse
 */
public class BallotExtrema extends AbstractSequence {

  /** Statistic of the consecutive letters of the ballot sequence. */
  public enum Statistic {
    /** Largest ascent. */
    ASCENT,
    /** Largest descent. */
    DESCENT,
    /** Number of descents. */
    DESCENTS,
    /** Number of flat steps. */
    FLATS
  }

  private final Statistic mStatistic;
  private final int mColumn;
  private Map<List<Integer>, Map<Integer, Z[]>> mCounts = new HashMap<>();
  private Z[] mRow = {Z.ONE};
  private int mIndex = 0;
  private int mLength = 0;

  /**
   * Construct the triangle or one of its columns.
   * @param offset first index
   * @param ascent true for ascents, false for descents
   * @param column fixed column, or -1 for the whole triangle
   */
  public BallotExtrema(final int offset, final boolean ascent, final int column) {
    this(offset, ascent ? Statistic.ASCENT : Statistic.DESCENT, column);
  }

  /**
   * Construct the triangle or one of its columns.
   * @param offset first index
   * @param statistic step statistic
   * @param column fixed column, or -1 for the whole triangle
   */
  public BallotExtrema(final int offset, final Statistic statistic, final int column) {
    super(offset);
    mStatistic = statistic;
    mColumn = column;
    mCounts.put(Collections.emptyList(), Collections.singletonMap(0, mRow));
  }

  private int update(final int k, final int step) {
    switch (mStatistic) {
      case ASCENT:
        return Math.max(k, step);
      case DESCENT:
        return Math.max(k, -step);
      case DESCENTS:
        return step < 0 ? k + 1 : k;
      case FLATS:
        return mLength > 1 && step == 0 ? k + 1 : k;
      default:
        throw new IllegalStateException();
    }
  }

  private void advance() {
    ++mLength;
    mRow = new Z[1 + (mColumn < 0 ? mLength : mColumn)];
    Arrays.fill(mRow, Z.ZERO);
    final Map<List<Integer>, Map<Integer, Z[]>> next = new HashMap<>();
    for (final Map.Entry<List<Integer>, Map<Integer, Z[]>> state : mCounts.entrySet()) {
      final List<Integer> shape = state.getKey();
      // The multiplicities of successive letters must remain nonincreasing.
      for (int j = 0; j <= shape.size(); ++j) {
        final int count = j == shape.size() ? 0 : shape.get(j);
        if (j == 0 || count < shape.get(j - 1)) {
          final List<Integer> child = new ArrayList<>(shape);
          if (count == 0) {
            child.add(1);
          } else {
            child.set(j, count + 1);
          }
          final Z[] totals = new Z[mRow.length];
          Arrays.fill(totals, Z.ZERO);
          // The child and its last letter determine the parent shape uniquely.
          next.computeIfAbsent(child, key -> new HashMap<>()).put(j, totals);
          for (final Map.Entry<Integer, Z[]> last : state.getValue().entrySet()) {
            final int step = j - last.getKey();
            final Z[] old = last.getValue();
            for (int k = 0; k < old.length; ++k) {
              if (!old[k].isZero()) {
                final int index = update(k, step);
                if (index < totals.length) {
                  totals[index] = totals[index].add(old[k]);
                  mRow[index] = mRow[index].add(old[k]);
                }
              }
            }
          }
        }
      }
    }
    mCounts = next;
    mIndex = 0;
  }

  @Override
  public Z next() {
    if (mColumn >= 0) {
      if (mLength == 0 && getOffset() == 0 && mIndex == 0) {
        ++mIndex;
        return mColumn == 0 ? Z.ONE : Z.ZERO;
      }
      do {
        advance();
      } while (mLength < getOffset());
      return mRow[mColumn];
    }
    if (mIndex == mRow.length) {
      advance();
    }
    return mRow[mIndex++];
  }
}
