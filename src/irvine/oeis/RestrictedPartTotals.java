package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.math.z.Z;

/**
 * Total marked parts over partitions with a restriction on the allowed parts.
 * @author Gregory Morse
 */
public class RestrictedPartTotals extends AbstractSequence {

  /** Mark every part of a distinct partition, or every copy of an extreme part. */
  protected enum Mark {
    DISTINCT, SMALLEST, LARGEST
  }

  private final IntPredicate mAllowed;
  private final Mark mMark;
  private int mN;

  /**
   * Construct the part totals.
   * @param offset first index
   * @param allowed test for allowed parts
   * @param mark marking rule
   */
  protected RestrictedPartTotals(final int offset, final IntPredicate allowed, final Mark mark) {
    super(offset);
    mAllowed = allowed;
    mMark = mark;
    mN = offset - 1;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final Z[] totals = new Z[n + 1];
    Arrays.fill(totals, Z.ZERO);
    for (int i = 1; i <= n; ++i) {
      // Introduce the marked extreme last.
      final int k = mMark == Mark.SMALLEST ? n + 1 - i : i;
      if (mAllowed.test(k)) {
        if (mMark == Mark.DISTINCT) {
          for (int j = n; j >= k; --j) {
            totals[j] = totals[j].add(totals[j - k]).add(counts[j - k]);
            counts[j] = counts[j].add(counts[j - k]);
          }
        } else {
          for (int j = k; j <= n; ++j) {
            counts[j] = counts[j].add(counts[j - k]);
          }
          // Remove one or more copies of k, counting each possible mark.
          for (int j = n - k; j >= 0; j -= k) {
            totals[n] = totals[n].add(counts[j]);
          }
        }
      }
    }
    return totals[n];
  }
}
