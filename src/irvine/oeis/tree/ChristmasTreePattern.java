package irvine.oeis.tree;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Rows of the Christmas tree pattern in breadth-first order.
 * @author Gregory Morse
 */
public class ChristmasTreePattern {

  private final Queue<String[]> mRows = new ArrayDeque<>();

  /** Start with the one-bit words. */
  public ChristmasTreePattern() {
    mRows.add(new String[] {"0", "1"});
  }

  /**
   * Return the next row, preserving leading zeros.
   * @return row of binary words
   */
  public String[] nextRow() {
    final String[] row = mRows.remove();
    if (row.length > 1) {
      final String[] left = new String[row.length - 1];
      for (int k = 1; k < row.length; ++k) {
        left[k - 1] = row[k] + "0";
      }
      mRows.add(left);
    }
    final String[] right = new String[row.length + 1];
    right[0] = row[0] + "0";
    for (int k = 0; k < row.length; ++k) {
      right[k + 1] = row[k] + "1";
    }
    mRows.add(right);
    return row;
  }
}
