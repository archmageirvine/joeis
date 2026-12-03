package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts compositions with unequal adjacent parts and their circular or palindromic variants.
 * @author Gregory Morse
 */
public class CarlitzCompositionSequence extends AbstractSequence {

  /** Which compositions to count. */
  public enum Mode {
    /** Linear compositions. */
    LINEAR,
    /** Linear compositions with the additional last-to-first adjacency condition. */
    CLOSED,
    /** Circular compositions modulo rotation. */
    NECKLACE,
    /** Circular compositions fixed by reversal modulo rotation. */
    SYMMETRIC,
    /** Circular compositions modulo rotation and reversal. */
    DIHEDRAL,
    /** Linear palindromic compositions. */
    PALINDROME,
    /** Rooted cyclic compositions palindromic after omitting the first part. */
    TYPE_II,
    /** Linear compositions with first and last parts equal. */
    EQUAL_ENDS,
    /** Total number of maximal increasing runs in linear compositions. */
    INCREASING_RUNS
  }

  /** Permitted positive part sizes. */
  public enum PartSet {
    /** All positive integers. */
    ALL,
    /** Odd integers. */
    ODD,
    /** Integers at least two. */
    ABOVE_ONE,
    /** Prime numbers. */
    PRIME,
    /** Squarefree numbers. */
    SQUAREFREE,
    /** Positive powers of primes. */
    PRIME_POWER,
    /** Positive triangular numbers. */
    TRIANGULAR,
    /** Positive squares. */
    SQUARE;

    private boolean contains(final int n) {
      switch (this) {
        case ODD:
          return (n & 1) != 0;
        case ABOVE_ONE:
          return n > 1;
        case PRIME:
          return Functions.BIG_OMEGA.i(n) == 1;
        case SQUAREFREE:
          return Functions.MOBIUS.i(n) != 0;
        case PRIME_POWER:
          return Functions.OMEGA.i(n) == 1;
        case TRIANGULAR:
          return Z.valueOf(8L * n + 1).isSquare();
        case SQUARE:
          return Z.valueOf(n).isSquare();
        default:
          return true;
      }
    }
  }

  private static final class Weight {
    private long mS;
    private long mT;
    private long mJ;
    private long mU;
    private long mLinear;

    private void part(final int n, final int size) {
      final int q = n / size;
      final int sign = (q & 1) == 0 ? -1 : 1;
      mS += sign;
      mT += (long) sign * q;
      mJ += (long) sign * size;
      if (sign > 0) {
        mU += (q & 3) == 1 ? 1 : -1;
      }
    }
  }

  private final Mode mMode;
  private final PartSet mPartSet;
  private final boolean mOne;
  private final boolean mReflection;
  private final boolean mRotation;
  private final boolean mRooted;
  private final List<Weight> mWeights = new ArrayList<>();
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mPalindromes = new ArrayList<>();
  private final List<Z> mLogDerivative = new ArrayList<>();
  private final List<Z> mMarkedParts = new ArrayList<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param mode counting convention
   * @param parts allowed positive part sizes
   */
  public CarlitzCompositionSequence(final int offset, final Mode mode, final PartSet parts) {
    super(offset);
    mN = offset - 1;
    mMode = mode;
    mPartSet = parts;
    mOne = parts.contains(1);
    mReflection = mode == Mode.PALINDROME || mode == Mode.TYPE_II || mode == Mode.SYMMETRIC || mode == Mode.DIHEDRAL;
    mRotation = mode == Mode.NECKLACE || mode == Mode.DIHEDRAL;
    mRooted = mode == Mode.CLOSED || mode == Mode.EQUAL_ENDS || mode == Mode.INCREASING_RUNS;
    mWeights.add(new Weight());
    mCounts.add(Z.ONE);
    mPalindromes.add(Z.ZERO);
    mLogDerivative.add(Z.ZERO);
    mMarkedParts.add(Z.ZERO);
  }

  private static Z addMultiple(final Z total, final Z value, final long factor) {
    if (factor == 0) {
      return total;
    }
    if (factor == 1) {
      return total.add(value);
    }
    if (factor == -1) {
      return total.subtract(value);
    }
    return total.add(value.multiply(factor));
  }

  private void append(final int n) {
    final Weight w = new Weight();
    for (int d = 1; d <= n / d; ++d) {
      if (n % d == 0) {
        if (mPartSet.contains(d)) {
          w.part(n, d);
        }
        final int e = n / d;
        if (e != d && mPartSet.contains(e)) {
          w.part(n, e);
        }
      }
    }
    // C=1/(1-S), for S=sum x^part/(1+x^part). If 1 is allowed,
    // cancel its dense alternating contributions by multiplying by 1+x.
    w.mLinear = mOne ? w.mS + mWeights.get(n - 1).mS - (n == 1 ? 1 : 0) : w.mS;
    mWeights.add(w);
    Z c = n == 1 && mOne ? Z.ONE : Z.ZERO;
    Z marked = Z.ZERO;
    Z derivative = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final Weight coefficient = mWeights.get(j);
      final Z previous = mCounts.get(n - j);
      c = addMultiple(c, previous, coefficient.mLinear);
      if (mRooted) {
        marked = addMultiple(marked, previous, coefficient.mT);
      }
      if (mRotation) {
        derivative = addMultiple(derivative, previous, j * coefficient.mS);
      }
    }
    mCounts.add(c);
    if (mRooted) {
      mMarkedParts.add(marked);
    }
    if (mRotation) {
      // Logarithmic derivative of the Smirnov-word cycle determinant.
      mLogDerivative.add(derivative.subtract(w.mJ));
    }
    if (mReflection) {
      // Palindromes have a unique central part, weighted by x, with all
      // other parts doubled. Their series is U(x) C(x^2).
      Z p = Z.ZERO;
      for (int j = 0; j <= n / 2; ++j) {
        p = addMultiple(p, mCounts.get(j), mWeights.get(n - 2 * j).mU);
      }
      mPalindromes.add(p);
    }
  }

  private Z rotationCount(final int n, final Z singleton) {
    Z total = Z.ZERO;
    for (int d = 1; d <= n / d; ++d) {
      if (n % d == 0) {
        final int e = n / d;
        total = addMultiple(total, mLogDerivative.get(e), Functions.PHI.l(d));
        if (e != d) {
          total = addMultiple(total, mLogDerivative.get(d), Functions.PHI.l(e));
        }
      }
    }
    return total.divide(n).add(singleton);
  }

  private Z reflectedPaths(final int n) {
    // Two fixed ends give U(x)^2 C(x^2)-S(x^2); an axis through
    // an edge would force two adjacent parts to be equal.
    Z total = Z.valueOf((n & 1) == 0 ? -mWeights.get(n / 2).mS : 0);
    for (int j = 1; j < n; ++j) {
      total = addMultiple(total, mPalindromes.get(n - j), mWeights.get(j).mU);
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mMode == Mode.INCREASING_RUNS ? Z.ZERO : Z.ONE;
    }
    while (mCounts.size() <= mN) {
      append(mCounts.size());
    }
    final Z single = mPartSet.contains(mN) ? Z.ONE : Z.ZERO;
    switch (mMode) {
      case PALINDROME:
        return mPalindromes.get(mN);
      case CLOSED:
        return mMarkedParts.get(mN).subtract(mWeights.get(mN).mS).add(single);
      case EQUAL_ENDS:
        return mCounts.get(mN).subtract(mMarkedParts.get(mN)).add(mWeights.get(mN).mS);
      case NECKLACE:
        return rotationCount(mN, single);
      case TYPE_II:
        return reflectedPaths(mN).add(single);
      case SYMMETRIC:
        return reflectedPaths(mN).divide2().add(single);
      case DIHEDRAL:
        return rotationCount(mN, single).add(reflectedPaths(mN).divide2()).add(single).divide2();
      case INCREASING_RUNS:
        // Reversal exchanges ascents and descents, so their totals agree.
        Z marked = mCounts.get(mN);
        for (int j = 1; j <= mN; ++j) {
          marked = marked.add(mMarkedParts.get(j).multiply(mCounts.get(mN - j)));
        }
        return marked.divide2();
      default:
        return mCounts.get(mN);
    }
  }
}
