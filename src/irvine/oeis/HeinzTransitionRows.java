package irvine.oeis;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a056.A056239;

/**
 * Read symmetric function transition matrices in global Heinz order
 * of the source partitions, retaining Heinz order within each row.
 * @author Gregory Morse
 */
public class HeinzTransitionRows extends Sequence1 {

  private final SymmetricFunctionTransition mSource;
  private final A056239 mWeight = new A056239();
  private final List<Deque<Z[]>> mRows = new ArrayList<>();
  private Z[] mRow = new Z[0];
  private int mCol;

  /**
   * Construct the irregular triangle.
   * @param source transition matrices in increasing degree
   */
  public HeinzTransitionRows(final SymmetricFunctionTransition source) {
    mSource = source;
    final Deque<Z[]> empty = new ArrayDeque<>();
    empty.add(new Z[] {Z.ONE});
    mRows.add(empty);
  }

  private void append() {
    final int size = Functions.PARTITIONS.z(mRows.size()).intValueExact();
    final Deque<Z[]> rows = new ArrayDeque<>();
    for (int i = 0; i < size; ++i) {
      final Z[] row = new Z[size];
      for (int j = 0; j < size; ++j) {
        row[j] = mSource.next();
      }
      rows.add(row);
    }
    mRows.add(rows);
  }

  @Override
  public Z next() {
    if (mCol == mRow.length) {
      final int degree = mWeight.next().intValueExact();
      while (degree >= mRows.size()) {
        append();
      }
      mRow = mRows.get(degree).remove();
      mCol = 0;
    }
    return mRow[mCol++];
  }
}
