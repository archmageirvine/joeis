package irvine.oeis.a339;

import java.util.Arrays;
import java.util.function.LongBinaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A339312 Sum over all partitions of n of the GCD of the number of parts and the number of distinct parts.
 * @author Gregory Morse
 */
public class A339312 extends AbstractSequence {

  private final LongBinaryOperator mWeight;
  private int mN;
  private Z[] mCounts;

  protected A339312(final int offset, final Z initial, final LongBinaryOperator weight) {
    super(offset);
    mWeight = weight;
    mN = offset - 1;
    mCounts = new Z[] {initial};
  }

  /** Construct the sequence. */
  public A339312() {
    this(0, Z.ZERO, Functions.GCD::l);
  }

  protected void add(final int k, final int d, final Z[] row, final Z[] counts) {
    final long w = mWeight.applyAsLong(k, d);
    if (w != 0) {
      for (int n = k; n < counts.length; ++n) {
        counts[n] = counts[n].add(row[n].multiply(w));
      }
    }
  }

  /**
   * Count partitions by number of distinct parts and sum.
   * @param size exclusive upper bound on the sum
   * @param seq optional accumulator for contributions by largest part
   * @return counts indexed by number of distinct parts and sum
   */
  public static Z[][] counts(final int size, final A339312 seq) {
    final Z[][] p = new Z[Functions.SQRT.i(2L * size) + 1][size];
    for (final Z[] row : p) {
      Arrays.fill(row, Z.ZERO);
    }
    p[0][0] = Z.ONE;
    // Conjugation changes length to largest part and preserves the number of distinct parts.
    final Z[] exact = new Z[size];
    for (int k = 1; k < size; ++k) {
      for (int d = Math.min(k, p.length - 1); d > 0; --d) {
        // Add one or more copies of k to a partition with d - 1 smaller part sizes.
        for (int n = k; n < size; ++n) {
          exact[n] = n < 2 * k ? p[d - 1][n - k] : p[d - 1][n - k].add(exact[n - k]);
          p[d][n] = p[d][n].add(exact[n]);
        }
        if (seq != null) {
          seq.add(k, d, exact, seq.mCounts);
        }
      }
    }
    return p;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new Z[2 * mN];
      Arrays.fill(mCounts, Z.ZERO);
      counts(mCounts.length, this);
    }
    return mCounts[mN];
  }
}
