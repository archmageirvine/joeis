package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a006.A006128;

/**
 * Weighted occurrences of extremal parts across integer partitions.
 * @author Gregory Morse
 */
public class ExtremalPartWeight extends AbstractSequence {

  /** Endpoint selection. */
  public enum Mode {
    /** Least part. */
    MIN,
    /** Greatest part. */
    MAX,
    /** Least or greatest part, counted once if equal. */
    EITHER,
    /** Neither endpoint. */
    INTERIOR,
    /** All parts other than the least. */
    EXCLUDE_MIN,
    /** All parts other than the greatest. */
    EXCLUDE_MAX
  }

  private final Mode mMode;
  private final boolean mOdd;
  private final boolean mDistinct;
  private final boolean mMultiplicity;
  private final boolean mWeight;
  private final A006128 mTotal = new A006128();
  private int mN;
  private Z[] mCounts = new Z[0];

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param mode endpoint selection
   * @param odd restrict part sizes to odd integers
   * @param distinct require distinct parts
   * @param multiplicity count every copy of a selected part
   * @param weight weight a selected part by its size
   */
  protected ExtremalPartWeight(final int offset, final Mode mode, final boolean odd, final boolean distinct,
                               final boolean multiplicity, final boolean weight) {
    super(offset);
    mN = offset - 1;
    mMode = mode;
    mOdd = odd;
    mDistinct = distinct;
    mMultiplicity = multiplicity;
    mWeight = weight;
    if (mMode == Mode.INTERIOR) {
      mTotal.skip(offset);
    }
  }

  private void sweep(final int size, final boolean largest) {
    final Z[] counts = new Z[size];
    final Z[] copies = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int j = 1; j < size; ++j) {
      final int p = largest ? j : size - j;
      if (mOdd && (p & 1) == 0) {
        continue;
      }
      for (int k = p; k < size; ++k) {
        final int n = mDistinct ? size - 1 - (k - p) : k;
        // Previously admitted parts are strictly below or above p.
        // After adding one copy of p, the unrestricted series counts
        // all multiplicities; summing its shifts counts every copy.
        Z add = counts[n - p];
        counts[n] = counts[n].add(add);
        if (mMultiplicity && !mDistinct) {
          if (n >= 2 * p) {
            add = add.add(copies[n - p]);
          }
          copies[n] = add;
        }
        if (!add.isZero()) {
          mCounts[n] = mCounts[n].add(mWeight ? add.multiply(p) : add);
        }
      }
    }
  }

  private void extend() {
    // Keep the work of one extension small: a sweep is quadratic in size.
    final int size = Math.max(16, Math.addExact(mCounts.length, mCounts.length / 2));
    mCounts = new Z[size];
    Arrays.fill(mCounts, Z.ZERO);
    if (mMode != Mode.MAX && mMode != Mode.EXCLUDE_MAX) {
      sweep(size, false);
    }
    if (mMode != Mode.MIN && mMode != Mode.EXCLUDE_MIN) {
      sweep(size, true);
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      extend();
    }
    switch (mMode) {
      case EITHER:
      case INTERIOR:
        final Z endpoints = mN == 0 ? Z.ZERO : mCounts[mN].subtract(Functions.SIGMA1.z(mN));
        return mMode == Mode.EITHER ? endpoints : mTotal.next().subtract(endpoints);
      case EXCLUDE_MIN:
      case EXCLUDE_MAX:
        return Functions.PARTITIONS.z(mN).multiply(mN).subtract(mCounts[mN]);
      default:
        return mCounts[mN];
    }
  }
}
