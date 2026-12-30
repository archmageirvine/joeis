package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.GreedyLineMex;

/**
 * A308201 Sprague-Grundy values for Maharaja Nim on an infinite single-quadrant board scanned by upwards antidiagonals.
 * @author Gregory Morse
 */
public class A308201 extends AbstractSequence {

  /** Positions to read from the board. */
  protected enum Section {
    /** All positions. */
    ALL,
    /** First row. */
    ROW,
    /** First column. */
    COLUMN,
    /** Main diagonal. */
    DIAGONAL
  }

  private final Section mSection;
  private final int mFirst;
  private final GreedyLineMex mLines = new GreedyLineMex(true);
  private final int[][] mRecent = new int[4][];
  private int mD = -1;
  private int mX = 0;

  protected A308201(final int first, final Section section) {
    super(first);
    mFirst = first;
    mSection = section;
  }

  /** Construct the sequence. */
  public A308201() {
    this(0, Section.ALL);
  }

  private void exclude(final int x, final int y) {
    if (x >= 0 && y >= 0) {
      mLines.exclude(mRecent[(x + y) & 3][x]);
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mX > mD) {
        ++mD;
        mRecent[mD & 3] = new int[mD + 1];
        mX = 0;
      }
      final int x = mX++;
      final int y = mD - x;
      // Only four knight moves reach earlier antidiagonals.
      exclude(x - 1, y - 2);
      exclude(x - 2, y - 1);
      exclude(x + 1, y - 2);
      exclude(x - 2, y + 1);
      final int v = mLines.fill(x, y);
      mRecent[mD & 3][x] = v;
      if (mSection == Section.ALL || (mSection == Section.ROW && y == 0)
        || (mSection == Section.COLUMN && x == 0) || (mSection == Section.DIAGONAL && x == y)) {
        return Z.valueOf(mFirst + v);
      }
    }
  }
}
