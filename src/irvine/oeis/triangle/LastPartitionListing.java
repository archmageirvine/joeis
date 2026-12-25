package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * List the parts in ordered versions of the last modular partition section.
 * @author Gregory Morse
 */
public class LastPartitionListing extends Sequence1 {

  /** Order of the terms within a row. */
  protected enum Order {
    /** Order the partitions by comparing their parts from largest to smallest. */
    LEXICOGRAPHIC,
    /** Compare partitions from smallest to largest, but list their parts in descending order. */
    REVERSE_LEXICOGRAPHIC,
    /** Reverse the flattened lexicographic row. */
    REFLECTED
  }

  private final Order mOrder;
  private int mN = 0;
  private Z mOnes = Z.ZERO;
  private List<Integer> mParts = new ArrayList<>();
  private int mK = 0;

  /**
   * Construct the ordered part list.
   * @param order order within the row
   */
  protected LastPartitionListing(final Order order) {
    mOrder = order;
  }

  private static int compareFromEnd(final int[] a, final int[] b) {
    for (int j = 1; j <= Math.min(a.length, b.length); ++j) {
      final int c = Integer.compare(b[b.length - j], a[a.length - j]);
      if (c != 0) {
        return c;
      }
    }
    return Integer.compare(b.length, a.length);
  }

  private void advance() {
    ++mN;
    final List<int[]> head = new ArrayList<>();
    final IntegerPartition partitions = new IntegerPartition(mN);
    int[] p;
    while ((p = partitions.next()) != null) {
      if (p[p.length - 1] > 1) {
        head.add(p);
      }
    }
    if (mOrder == Order.REVERSE_LEXICOGRAPHIC) {
      head.sort(LastPartitionListing::compareFromEnd);
    }
    mParts = new ArrayList<>();
    for (final int[] partition : head) {
      for (final int part : partition) {
        mParts.add(part);
      }
    }
    if (mOrder == Order.LEXICOGRAPHIC && mN == 1) {
      mParts.add(0); // The first row has no parts greater than one.
    }
    mK = 0;
    mOnes = mOrder == Order.LEXICOGRAPHIC ? Z.ZERO : LastPartitionSection.count(mN, 1);
  }

  @Override
  public Z next() {
    if (mK == mParts.size() && mOnes.isZero()) {
      advance();
    }
    if (!mOnes.isZero() && (mOrder == Order.REFLECTED || mK == mParts.size())) {
      mOnes = mOnes.subtract(1);
      return Z.ONE;
    }
    return Z.valueOf(mParts.get(mOrder == Order.REFLECTED ? mParts.size() - 1 - mK++ : mK++));
  }
}
