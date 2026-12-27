package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Heinz numbers of partitions in successive weight rows.
 * @author Gregory Morse
 */
public class HeinzPartitionRows extends AbstractSequence {

  /** Order within each weight. */
  protected enum Order {
    /** Compare Heinz numbers. */
    HEINZ,
    /** Compare descending parts lexicographically. */
    DESCENDING_PARTS,
    /** Compare ascending parts lexicographically. */
    ASCENDING_PARTS
  }

  private final IntFunction<List<Z>> mRows;
  private Iterator<Z> mCurrent = List.<Z>of().iterator();
  private int mN = -1;

  /**
   * Construct the array with a custom row generator.
   * @param offset initial index
   * @param rows function returning the row of a given weight
   */
  protected HeinzPartitionRows(final int offset, final IntFunction<List<Z>> rows) {
    super(offset);
    mRows = rows;
  }

  /**
   * Construct the array with partitions filtered and sorted within each row.
   * @param offset initial index
   * @param order comparison of partitions of equal weight and equal length when length is compared
   * @param length compare lengths first: positive for increasing, negative for decreasing, zero for neither
   * @param direction positive for lexicographic order, negative for its reverse
   * @param accept predicate on the parts in decreasing order
   */
  protected HeinzPartitionRows(final int offset, final Order order, final int length, final int direction, final Predicate<int[]> accept) {
    this(offset, n -> row(n, order, length, direction, accept));
  }

  private static Z encode(final int[] partition) {
    Z result = Z.ONE;
    for (final int part : partition) {
      result = result.multiply(Functions.PRIME.z(part));
    }
    return result;
  }

  private static int compare(final int[] a, final int[] b, final Order order, final int length, final int direction) {
    final int c = Integer.compare(a.length, b.length);
    if (length != 0 && c != 0) {
      return length * c;
    }
    if (order == Order.HEINZ) {
      return encode(a).compareTo(encode(b));
    }
    if (order == Order.DESCENDING_PARTS) {
      return direction * Integer.signum(Arrays.compare(a, b));
    }
    for (int i = 1; i <= Math.min(a.length, b.length); ++i) {
      final int d = Integer.compare(a[a.length - i], b[b.length - i]);
      if (d != 0) {
        return direction * d;
      }
    }
    return direction * c;
  }

  private static List<Z> row(final int n, final Order order, final int length, final int direction, final Predicate<int[]> accept) {
    final List<int[]> parts = IntegerPartition.iterate(n, new ArrayList<>(), (list, p) -> {
      if (accept.test(p)) {
        list.add(p);
      }
      return list;
    });
    if (order != Order.HEINZ || length != 0) {
      parts.sort((a, b) -> compare(a, b, order, length, direction));
    }
    final List<Z> row = new ArrayList<>(parts.size());
    for (final int[] p : parts) {
      row.add(encode(p));
    }
    if (order == Order.HEINZ && length == 0) {
      row.sort(Z::compareTo);
    }
    return row;
  }

  @Override
  public Z next() {
    while (!mCurrent.hasNext()) {
      mCurrent = mRows.apply(++mN).iterator();
    }
    return mCurrent.next();
  }
}
