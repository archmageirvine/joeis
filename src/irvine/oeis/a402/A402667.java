package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402667 Total number of boxes, at all depths, after n steps on an initially empty table, where each step puts an empty box at the right end of the table row and then, as long as any row (on the table or inside a box) has two neighboring boxes that are both empty or both nonempty with identical last inner boxes, discards the right box and appends an empty box to the row inside the left box.
 * @author Sean A. Irvine
 */
public class A402667 extends Sequence1 {

  // After Alper Ferudun

  /**
   * A recursively nested row of boxes.
   */
  private static class Row extends ArrayList<Row> {
    private static final long serialVersionUID = 1L;
  }

  private final Row mTable = new Row();

  /**
   * Add a new box, performing all possible merges.
   * @param row the row to modify
   */
  private static void add(final Row row) {
    row.add(new Row());
    while (row.size() >= 2) {
      final Row left = row.get(row.size() - 2);
      final Row right = row.get(row.size() - 1);
      if (left.isEmpty() != right.isEmpty() || (!left.isEmpty()  && !left.get(left.size() - 1).equals(right.get(right.size() - 1)))) {
        break;
      }
      row.remove(row.size() - 1);
      add(left);
    }
  }

  /**
   * Calculate the recursive size of a row.
   * @param row the row
   * @return its size
   */
  private static Z size(final Row row) {
    Z sum = Z.ZERO;
    for (final Row box : row) {
      sum = sum.add(Z.ONE).add(size(box));
    }
    return sum;
  }

  @Override
  public Z next() {
    add(mTable);
    return size(mTable);
  }
}
