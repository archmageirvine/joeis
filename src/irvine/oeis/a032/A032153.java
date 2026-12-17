package irvine.oeis.a032;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A032153 Number of ways to partition n elements into pie slices of different sizes.
 * @author Sean A. Irvine
 */
public class A032153 extends Sequence0 {

  private final int mFirst;
  private final int mStep;
  private final ArrayList<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param first smallest permitted size
   * @param step spacing between permitted sizes
   */
  protected A032153(final int first, final int step) {
    mFirst = first;
    mStep = step;
  }

  /** Construct the sequence. */
  public A032153() {
    this(1, 1);
  }

  protected Z count(final int n, final int parts) {
    if (n < 0 || parts >= mRows.get(n).length) {
      return Z.ZERO;
    }
    return mRows.get(n)[parts];
  }

  protected int maxParts(final int n) {
    int k = 0;
    while ((long) (k + 1) * (2L * mFirst + (long) k * mStep) <= 2L * n) {
      ++k;
    }
    return k;
  }

  protected Z partitions(final int n, final int k) {
    // Subtract one step from each part, first removing the smallest size if present.
    return count(n - k * mStep, k).add(count(n - mFirst - (k - 1) * mStep, k - 1));
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[maxParts(n) + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    Z sum = row[0];
    Z factorial = Z.ONE;
    for (int k = 1; k < row.length; ++k) {
      row[k] = partitions(n, k);
      // The k distinct slices have (k-1)! circular orders.
      sum = sum.add(row[k].multiply(factorial));
      factorial = factorial.multiply(k);
    }
    mRows.add(row);
    return sum;
  }
}
