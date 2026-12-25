package irvine.oeis;

import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Exact coefficient extrema of products with factors of the form 1 + c*x^d.
 * @author Gregory Morse
 */
public class BinomialProductPeaks extends AbstractSequence {

  /** Statistic of the coefficients or of the peak positions. */
  protected enum Statistic {
    /** Largest coefficient. */
    MAX,
    /** Largest coefficient magnitude. */
    ABSOLUTE_MAX,
    /** Magnitude of the smallest coefficient. */
    NEGATIVE_EXTREME,
    /** Smallest degree with the largest coefficient in a symmetric positive product. */
    FIRST,
    /** Largest degree with the largest coefficient in a symmetric positive product. */
    LAST,
    /** Whether the symmetric positive product has a unique largest coefficient. */
    UNIQUE
  }

  private final int mFirst;
  private final IntUnaryOperator mExponent;
  private final IntUnaryOperator mScalar;
  private final IntBinaryOperator mMultiplicity;
  private final boolean mReciprocal;
  private final boolean mRebuild;
  private final Statistic mStatistic;
  private int mN;
  private int mDegree;
  private boolean mNegateReflection;
  private Z[] mCoefficients = {Z.ONE};

  /**
   * Define the factors and the coefficient statistic.
   * @param first starting factor index
   * @param exponent monomial exponent by factor index
   * @param scalar monomial coefficient by factor index
   * @param multiplicity factor exponent by factor index and outer n
   * @param reciprocal true if every monomial coefficient is 1 or -1
   * @param rebuild true if existing factor multiplicities depend on outer n
   * @param statistic desired statistic
   */
  protected BinomialProductPeaks(final int first, final IntUnaryOperator exponent, final IntUnaryOperator scalar,
                                 final IntBinaryOperator multiplicity, final boolean reciprocal, final boolean rebuild,
                                 final Statistic statistic) {
    this(0, first, exponent, scalar, multiplicity, reciprocal, rebuild, statistic);
  }

  /**
   * Define the factors and statistic at an explicit starting index.
   * @param offset first sequence index
   * @param first starting factor index
   * @param exponent monomial exponent by factor index
   * @param scalar monomial coefficient by factor index
   * @param multiplicity factor exponent by factor index and outer n
   * @param reciprocal true if every monomial coefficient is 1 or -1
   * @param rebuild true if existing factor multiplicities depend on outer n
   * @param statistic desired statistic
   */
  protected BinomialProductPeaks(final int offset, final int first, final IntUnaryOperator exponent, final IntUnaryOperator scalar,
                                 final IntBinaryOperator multiplicity, final boolean reciprocal, final boolean rebuild,
                                 final Statistic statistic) {
    super(offset);
    mN = offset - 1;
    mFirst = first;
    mExponent = exponent;
    mScalar = scalar;
    mMultiplicity = multiplicity;
    mReciprocal = reciprocal;
    mRebuild = rebuild;
    mStatistic = statistic;
  }

  private Z coefficient(final int k) {
    if (k < 0 || k > mDegree) {
      return Z.ZERO;
    }
    if (k < mCoefficients.length) {
      return mCoefficients[k];
    }
    final Z reflection = mCoefficients[mDegree - k];
    return mNegateReflection ? reflection.negate() : reflection;
  }

  private void append(final int d, final int scalar) {
    final int degree = Math.addExact(mDegree, d);
    final Z[] next = new Z[(mReciprocal ? degree / 2 : degree) + 1];
    for (int k = 0; k < next.length; ++k) {
      final Z c = coefficient(k);
      if (k < d) {
        next[k] = c;
      } else {
        final Z shifted = coefficient(k - d);
        next[k] = scalar == 1 ? c.add(shifted) : scalar == -1 ? c.subtract(shifted) : c.add(shifted.multiply(scalar));
      }
    }
    mDegree = degree;
    mCoefficients = next;
    mNegateReflection ^= mReciprocal && scalar == -1;
  }

  private Z measured(final Z coefficient) {
    if (mNegateReflection || mStatistic == Statistic.ABSOLUTE_MAX) {
      return coefficient.abs();
    }
    return mStatistic == Statistic.NEGATIVE_EXTREME ? coefficient.negate() : coefficient;
  }

  @Override
  public Z next() {
    ++mN;
    if (mRebuild) {
      mDegree = 0;
      mCoefficients = new Z[] {Z.ONE};
      mNegateReflection = false;
    }
    final int start = mRebuild || mDegree == 0 ? mFirst : Math.max(mN, mFirst);
    for (int k = start; k <= mN; ++k) {
      final int exponent = mExponent.applyAsInt(k);
      final int scalar = mScalar.applyAsInt(k);
      final int multiplicity = mMultiplicity.applyAsInt(k, mN);
      for (int j = 0; j < multiplicity; ++j) {
        append(exponent, scalar);
      }
    }
    Z peak = measured(mCoefficients[0]);
    int first = 0;
    for (int k = 1; k < mCoefficients.length; ++k) {
      final Z candidate = measured(mCoefficients[k]);
      if (candidate.compareTo(peak) > 0) {
        peak = candidate;
        first = k;
      }
    }
    switch (mStatistic) {
      case FIRST:
        return Z.valueOf(first);
      case LAST:
        return Z.valueOf(mDegree - first);
      case UNIQUE:
        return 2L * first == mDegree ? Z.ONE : Z.ZERO;
      case NEGATIVE_EXTREME:
        return peak.abs();
      default:
        return peak;
    }
  }

  /**
   * Indices with a unique, or a repeated, peak in the ordinary subset-sum product.
   * @author Gregory Morse
   */
  public static class UniquenessIndices extends Sequence1 {
    private final boolean mUnique;
    private final BinomialProductPeaks mPeaks = new BinomialProductPeaks(1, k -> k, k -> 1, (k, n) -> 1,
      true, false, Statistic.UNIQUE);
    private long mIndex = -1;

    /**
     * Select indices by the uniqueness of their peak.
     * @param unique true to select unique peaks
     */
    protected UniquenessIndices(final boolean unique) {
      mUnique = unique;
    }

    @Override
    public Z next() {
      do {
        ++mIndex;
      } while (mPeaks.next().isOne() != mUnique);
      return Z.valueOf(mIndex);
    }
  }
}
