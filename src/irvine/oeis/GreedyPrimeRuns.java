package irvine.oeis;

import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Greedy sequences with local restrictions on consecutive multiples of each prime.
 * @author Gregory Morse
 */
public class GreedyPrimeRuns extends Sequence1 {

  /** Variations on the fixed-length run rule. */
  protected enum Rule {
    /** Fixed length. */
    EXACT,
    /** Minimum length, without an upper bound. */
    MINIMUM,
    /** Fixed length on odd integers. */
    ODD,
    /** Fixed length on squarefree integers. */
    SQUAREFREE,
    /** Fixed length and equal valuations throughout a run. */
    VALUATION,
    /** Fixed length and consecutive terms must share a factor. */
    ADJACENT,
    /** Fixed length and terms must increase. */
    INCREASING
  }

  private static final int SMALL_BITS = 26;
  private static final int SMALL_LIMIT = 1 << SMALL_BITS;
  private static final int SMALL_MULTIPLES = 16;
  private final int mLength;
  private final Rule mRule;
  private final BitSet[] mUsedMultiples = new BitSet[SMALL_MULTIPLES + 1];
  private final Set<Z> mUsedLarge = new HashSet<>();
  private final Map<Z, Z> mFirst = new HashMap<>();
  private Map<Z, Integer> mAge = new HashMap<>();
  private Z mRequired = Z.ONE;
  private Z mForbidden = Z.ONE;
  private Z mRequiredRadical = Z.ONE;
  private Z mPrevious = Z.ZERO;
  private int mPrimeAge = 0;

  /**
   * Choose the run rule.
   * @param length constrained number of consecutive multiples
   * @param rule variant of the constraint
   */
  protected GreedyPrimeRuns(final int length, final Rule rule) {
    mLength = length;
    mRule = rule;
    for (int k = 1; k < mUsedMultiples.length; ++k) {
      mUsedMultiples[k] = new BitSet();
    }
    if (mRule == Rule.ODD) {
      mForbidden = Z.TWO;
    }
  }

  /**
   * Test whether a positive integer has appeared.
   * @param n number to test
   * @return true if it has appeared
   */
  public boolean contains(final Z n) {
    return n.bitLength() <= SMALL_BITS ? mUsedMultiples[1].get(n.intValueExact()) : mUsedLarge.contains(n);
  }

  private Z firstUnused() {
    Z quotient = mFirst.getOrDefault(mRequired, Z.ONE);
    if (mRule == Rule.INCREASING) {
      return quotient.max(mPrevious.divide(mRequired).add(1));
    }
    if (mRequired.compareTo(Z.valueOf(SMALL_MULTIPLES)) <= 0 && quotient.bitLength() <= SMALL_BITS) {
      final int step = mRequired.intValueExact();
      quotient = Z.valueOf(mUsedMultiples[step].nextClearBit(quotient.intValueExact()));
    }
    while (contains(mRequired.multiply(quotient))) {
      quotient = quotient.add(1);
    }
    // Repeated small moduli benefit most from keeping a permanent cursor.
    if (mRequired.bitLength() <= 16) {
      mFirst.put(mRequired, quotient);
    }
    return quotient;
  }

  private void update(final Z value, final FactorSequence fs) {
    if (value.bitLength() <= SMALL_BITS) {
      final int v = value.intValueExact();
      for (int k = 1; k < mUsedMultiples.length; ++k) {
        if (v % k == 0) {
          mUsedMultiples[k].set(v / k);
        }
      }
    } else {
      mUsedLarge.add(value);
    }
    final Map<Z, Integer> ages = new HashMap<>();
    mRequired = Z.ONE;
    mForbidden = mRule == Rule.ODD ? Z.TWO : Z.ONE;
    mRequiredRadical = Z.ONE;
    mPrimeAge = 0;
    for (final Z p : fs.toZArray()) {
      final int age = Math.min(mLength, 1 + mAge.getOrDefault(p, 0));
      ages.put(p, age);
      if (value.equals(p)) {
        mPrimeAge = age;
      }
      if (age < mLength) {
        mRequired = mRequired.multiply(mRule == Rule.VALUATION ? p.pow(fs.getExponent(p)) : p);
        if (mRule == Rule.VALUATION) {
          mRequiredRadical = mRequiredRadical.multiply(p);
        }
      } else if (mRule != Rule.MINIMUM) {
        mForbidden = mForbidden.multiply(p);
      }
    }
    mAge = ages;
    mPrevious = value;
  }

  @Override
  public Z next() {
    Z quotient = firstUnused();
    final int step = mRequired.compareTo(Z.valueOf(SMALL_MULTIPLES)) <= 0 ? mRequired.intValueExact() : 0;
    while (true) {
      if (step > 0 && quotient.bitLength() <= SMALL_BITS) {
        final int index = quotient.intValueExact();
        if ((long) step * index < SMALL_LIMIT) {
          quotient = Z.valueOf(mUsedMultiples[step].nextClearBit(index));
        }
      }
      final Z value = mRequired.multiply(quotient);
      final boolean permitted = value.bitLength() < Long.SIZE && mForbidden.bitLength() < Long.SIZE
        ? Functions.GCD.l(value.longValue(), mForbidden.longValue()) == 1
        : value.gcd(mForbidden).isOne();
      if (permitted && !contains(value) && quotient.gcd(mRequiredRadical).isOne()) {
        final FactorSequence fs = Jaguar.factor(value);
        if ((mRule != Rule.SQUAREFREE || fs.isSquareFree())
          && (mRule != Rule.ADJACENT || hasFreshFactor(fs))) {
          update(value, fs);
          return value;
        }
      }
      quotient = quotient.add(1);
    }
  }

  private boolean hasFreshFactor(final FactorSequence fs) {
    for (final Z p : fs.toZArray()) {
      if (!mAge.containsKey(p)) {
        return true;
      }
    }
    return false;
  }

  /** Select prime terms occurring at a specified position in a run. */
  public static class PrimeTerms extends Sequence1 {
    private final GreedyPrimeRuns mSource;
    private final int mAge;
    private final boolean mPositions;
    private long mIndex = 0;

    /**
     * Select prime terms or their positions.
     * @param source underlying fixed-run sequence
     * @param age required run position, or 0 for any position
     * @param positions return positions instead of values
     */
    protected PrimeTerms(final GreedyPrimeRuns source, final int age, final boolean positions) {
      mSource = source;
      mAge = age;
      mPositions = positions;
    }

    @Override
    public Z next() {
      while (true) {
        ++mIndex;
        final Z value = mSource.next();
        if (mSource.mPrimeAge > 0 && (mAge == 0 || mSource.mPrimeAge == mAge)) {
          return mPositions ? Z.valueOf(mIndex) : value;
        }
      }
    }
  }
}
