package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Ballot sequences counted by their largest ascent or descent.
 * @author Gregory Morse
 */
public class BallotExtrema extends AbstractSequence {

  private final boolean mAscent;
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
    super(offset);
    mAscent = ascent;
    mColumn = column;
    mCounts.put(Collections.emptyList(), Collections.singletonMap(0, mRow));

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
            final int step = mAscent ? j - last.getKey() : last.getKey() - j;
            final Z[] old = last.getValue();
            if (step < totals.length) {
              for (int k = 0; k < old.length; ++k) {
                if (!old[k].isZero()) {
                  final int index = Math.max(k, step);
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
