package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A328171 Number of (necessarily strict) integer partitions of n with no two consecutive parts divisible.
 * @author Gregory Morse
 */
public class A328171 extends AbstractSequence {

  private final BiPredicate<Integer, Integer> mAllowed;
  private final List<int[]> mSmaller = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();

  protected A328171(final int offset, final BiPredicate<Integer, Integer> allowed) {
    super(offset);
    mAllowed = allowed;
    if (offset == 1) {
      mRows.add(new Z[] {Z.ONE});
    }
    mSmaller.add(new int[0]);
  }

  /** Construct the sequence. */
  public A328171() {
    this(0, (a, b) -> a % b != 0);
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (n == 0) {
      mRows.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    // The row for n counts partitions by largest part. Removing
    // this part leaves either the empty partition or an allowed pair.
    mSmaller.add(IntStream.rangeClosed(1, n).filter(k -> mAllowed.test(n, k)).toArray());
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    Z total = Z.ONE;
    for (int k = 1; k < n; ++k) {
      final Z[] rest = mRows.get(n - k);
      Z count = Z.ZERO;
      for (final int j : mSmaller.get(k)) {
        if (j >= rest.length) {
          break;
        }
        count = count.add(rest[j]);
      }
      row[k] = count;
      total = total.add(count);
    }
    mRows.add(row);
    return total;
  }
}
