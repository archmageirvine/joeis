package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Counts partitions in a fixed alphabet of part sizes, omitting divisors of the total.
 * @author Gregory Morse
 */
public class NondivisorPartPartitions extends Sequence0 {
  private final IntPredicate mAllowed;
  private final boolean mDistinct;
  private final Sequence mBase;
  private Z[] mSeries = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param allowed fixed alphabet of part sizes
   * @param distinct whether the parts must be distinct
   */
  public NondivisorPartPartitions(final IntPredicate allowed, final boolean distinct) {
    this(allowed, distinct, null);
  }

  /**
   * Construct the sequence from an existing generating function for the full alphabet.
   * @param allowed fixed alphabet of part sizes
   * @param distinct whether the parts must be distinct
   * @param base coefficients of the full alphabet's generating function, starting at index zero
   */
  public NondivisorPartPartitions(final IntPredicate allowed, final boolean distinct, final Sequence base) {
    mAllowed = allowed;
    mDistinct = distinct;
    mBase = base;
  }

  private void extend() {
    final int oldSize = mSeries.length;
    final int size = Math.max(16, Math.multiplyExact(oldSize, 2));
    if (mBase != null) {
      mSeries = Arrays.copyOf(mSeries, size);
      for (int n = oldSize; n < size; ++n) {
        mSeries[n] = mBase.next();
      }
    } else {
      mSeries = new Z[size];
      Arrays.fill(mSeries, Z.ZERO);
      mSeries[0] = Z.ONE;
      for (int d = 1; d < size; ++d) {
        if (mAllowed.test(d)) {
          if (mDistinct) {
            for (int n = size - 1; n >= d; --n) {
              mSeries[n] = mSeries[n].add(mSeries[n - d]);
            }
          } else {
            PartDivisorPartitions.addUnrestricted(mSeries, d);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    while (mN >= mSeries.length) {
      extend();
    }
    final Z[] row = Arrays.copyOf(mSeries, mN + 1);
    for (final Z divisor : Jaguar.factor(mN).divisorsSorted()) {
      final int d = divisor.intValueExact();
      if (mAllowed.test(d)) {
        if (mDistinct) {
          // Remove a factor 1+x^d by formal series division.
          for (int j = d; j <= mN; ++j) {
            row[j] = row[j].subtract(row[j - d]);
          }
        } else {
          // Remove a geometric factor by multiplication by 1-x^d.
          for (int j = mN; j >= d; --j) {
            row[j] = row[j].subtract(row[j - d]);
          }
        }
      }
    }
    return row[mN];
  }
}
