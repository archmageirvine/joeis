package irvine.oeis.a332;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A332287 Heinz numbers of integer partitions whose first differences (assuming the last part is zero) are not unimodal.
 * @author Gregory Morse
 */
public class A332287 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A332287() {
    super(false, A332287::accept);
  }

  /**
   * Construct the sequence for a specified type of first difference.
   * @param negate negate the differences
   * @param append append a zero to the partition
   */
  protected A332287(final boolean negate, final boolean append) {
    super(false, p -> !unimodal(differences(p, append), negate));
  }

  private static boolean accept(final int[] p) {
    return !unimodal(differences(p, true), false);
  }

  private static boolean unimodal(final int[] row, final boolean negate) {
    boolean falling = false;
    for (int k = 1; k < row.length; ++k) {
      final int direction = Integer.compare(row[k], row[k - 1]) * (negate ? -1 : 1);
      if (direction > 0 && falling) {
        return false;
      }
      falling |= direction < 0;
    }
    return true;
  }
}
