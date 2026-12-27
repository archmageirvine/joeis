package irvine.oeis.a089;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A089333 Number of partitions into a square number of parts.
 * @author Gregory Morse
 */
public class A089333 extends AbstractSequence {

  private final IntPredicate mAccept;
  private int mN;
  private Z[] mCounts = {Z.ONE};

  protected A089333(final int offset, final IntPredicate accept) {
    super(offset);
    mAccept = accept;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A089333() {
    this(0, Predicates.SQUARE::is);
  }

  protected int maxParts(final int n) {
    return n;
  }

  protected void accumulate(final Z[] counts, final Z[] row, final int k) {
    for (int n = k; n < counts.length; ++n) {
      counts[n] = counts[n].add(row[n]);
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = mN + (mN + 1) / 2;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] row = new Z[size];
      Arrays.fill(row, Z.ZERO);
      row[0] = Z.ONE;
      final int limit = maxParts(size - 1);
      for (int k = 1; k <= limit; ++k) {
        // Partitions into k parts, according as a 1 is present or not.
        System.arraycopy(row, k - 1, row, k, size - k);
        for (int n = 2 * k; n < size; ++n) {
          row[n] = row[n].add(row[n - k]);
        }
        if (mAccept.test(k)) {
          accumulate(mCounts, row, k);
        }
      }
    }
    return mCounts[mN];
  }
}
