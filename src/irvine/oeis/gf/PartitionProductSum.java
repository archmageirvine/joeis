package irvine.oeis.gf;

import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Weighted sums of shifted partial products of partition factors.
 * @author Gregory Morse
 */
public class PartitionProductSum extends Sequence0 {

  /** Factor contributed by a part of size j. */
  public enum Factor {
    /** 1+x^j. */
    DISTINCT,
    /** 1/(1-x^j). */
    UNRESTRICTED,
    /** (1+x^j)/(1-x^j). */
    OVERPARTITION,
    /** 1/(1+x^j). */
    ALTERNATING
  }

  private final Factor mFactor;
  private final IntUnaryOperator mMultiplicity;
  private final IntToLongFunction mShift;
  private final IntUnaryOperator mBound;
  private final IntFunction<Z> mWeight;
  private Z[] mCoeffs = new Z[0];
  private int mN = -1;

  /**
   * Construct the series, summing from k = 0.
   * @param factor type of factor
   * @param multiplicity exponent of the j-th factor
   * @param shift increasing initial degree of summand k
   * @param bound nondecreasing upper limit on part size for summand k
   * @param weight multiplier of summand k
   */
  public PartitionProductSum(final Factor factor, final IntUnaryOperator multiplicity, final IntToLongFunction shift, final IntUnaryOperator bound, final IntFunction<Z> weight) {
    mFactor = factor;
    mMultiplicity = multiplicity;
    mShift = shift;
    mBound = bound;
    mWeight = weight;
  }

  private void apply(final Z[] p, final int j, final int limit) {
    if (mFactor == Factor.DISTINCT || mFactor == Factor.OVERPARTITION) {
      for (int i = limit; i >= j; --i) {
        p[i] = p[i].add(p[i - j]);
      }
    }
    if (mFactor != Factor.DISTINCT) {
      for (int i = j; i <= limit; ++i) {
        p[i] = mFactor == Factor.ALTERNATING ? p[i].subtract(p[i - j]) : p[i].add(p[i - j]);
      }
    }
  }

  private void expand(final int n) {
    mCoeffs = new Z[n + 1];
    Arrays.fill(mCoeffs, Z.ZERO);
    final Z[] p = mCoeffs.clone();
    p[0] = Z.ONE;
    int j = 1;
    for (int k = 0; mShift.applyAsLong(k) <= n; ++k) {
      final int shift = (int) mShift.applyAsLong(k);
      // Successive summands need decreasing precision, so each factor is used only once.
      final int bound = Math.min(mBound.applyAsInt(k), n - shift);
      while (j <= bound) {
        final int mult = mMultiplicity.applyAsInt(j);
        for (int r = 0; r < mult; ++r) {
          apply(p, j, n - shift);
        }
        ++j;
      }
      final Z w = mWeight.apply(k);
      for (int i = shift; i <= n; ++i) {
        mCoeffs[i] = mCoeffs[i].add(p[i - shift].multiply(w));
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCoeffs.length) {
      expand(2 * mN + 1);
    }
    return mCoeffs[mN];
  }
}
