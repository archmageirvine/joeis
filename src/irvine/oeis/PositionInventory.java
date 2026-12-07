package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * An inventory row listing positions in earlier rows, ordered by the value at each position.
 * @author Gregory Morse
 */
public class PositionInventory extends Sequence1 {

  /** Rows and ordering used to construct the next row. */
  public enum Mode {
    /** All preceding rows, grouped by the binary length of each term. */
    BINARY_LENGTH,
    /** All preceding rows, grouped by the odd part of each term. */
    ODD_PART,
    /** The last two rows, older row first, grouped by term value. */
    FORWARD,
    /** The last two rows, newer row first, grouped by term value. */
    REVERSE
  }

  private final Mode mMode;
  private final List<Integer> mHistory = new ArrayList<>();
  private List<Integer> mPrevious = null;
  private List<Integer> mRow = List.of(1);
  private int mPosition = 0;

  /**
   * Construct the sequence.
   * @param mode the rule for producing a row
   */
  public PositionInventory(final Mode mode) {
    mMode = mode;
  }

  private int key(final int x) {
    switch (mMode) {
      case BINARY_LENGTH:
        return Integer.SIZE - Integer.numberOfLeadingZeros(x);
      case ODD_PART:
        return x >>> Integer.numberOfTrailingZeros(x);
      default:
        return x;
    }
  }

  private void collect(final Map<Integer, List<Integer>> positions, final List<Integer> row, final int offset) {
    int index = offset;
    for (final int value : row) {
      positions.computeIfAbsent(key(value), k -> new ArrayList<>()).add(++index);
    }
  }

  private void advance() {
    final Map<Integer, List<Integer>> positions = new TreeMap<>();
    if (mMode == Mode.BINARY_LENGTH || mMode == Mode.ODD_PART) {
      mHistory.addAll(mRow);
      collect(positions, mHistory, 0);
    } else if (mPrevious == null) {
      mPrevious = mRow;
      mPosition = 0;
      return;
    } else if (mMode == Mode.FORWARD) {
      collect(positions, mPrevious, 0);
      collect(positions, mRow, mPrevious.size());
    } else {
      collect(positions, mRow, 0);
      collect(positions, mPrevious, mRow.size());
    }
    mPrevious = mRow;
    mRow = new ArrayList<>();
    for (final List<Integer> indexes : positions.values()) {
      mRow.addAll(indexes);
    }
    mPosition = 0;
  }

  @Override
  public Z next() {
    if (mPosition == mRow.size()) {
      advance();
    }
    return Z.valueOf(mRow.get(mPosition++));
  }
}
