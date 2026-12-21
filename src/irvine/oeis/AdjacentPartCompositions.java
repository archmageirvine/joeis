package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Compositions with constrained transitions between parts, optionally up to rotation.
 * @author Gregory Morse
 */
public class AdjacentPartCompositions extends AbstractSequence {

  /** Allowed transitions. */
  public enum Rule {
    /** Consecutive parts are relatively prime. */
    COPRIME,
    /** Consecutive parts have a common factor greater than one. */
    COMMON_FACTOR,
    /** A part cannot be followed by one of its divisors. */
    NO_DIVISOR,
    /** Neither part divides the other. */
    INCOMPARABLE,
    /** All absolute differences are the same. */
    SAME_STEP,
    /** Absolute differences are one. */
    UNIT_STEP,
    /** Absolute differences are at most one. */
    SMALL_STEP
  }

  /** Boundary condition. */
  public enum Shape {
    /** No transition between the last part and the first. */
    LINEAR,
    /** Include the closing transition. */
    CIRCULAR,
    /** Include the closing transition and identify rotations. */
    NECKLACE
  }

  private final Rule mRule;
  private final Shape mShape;
  private final boolean mSingleton;
  private int mN;
  private Z[] mCounts = new Z[0];

  /**
   * Construct the sequence.
   * @param offset first index
   * @param rule transition restriction
   * @param shape boundary condition
   */
  protected AdjacentPartCompositions(final int offset, final Rule rule, final Shape shape) {
    this(offset, rule, shape, false);
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param rule transition restriction
   * @param shape boundary condition
   * @param singleton include singletons even if the closing transition fails
   */
  protected AdjacentPartCompositions(final int offset, final Rule rule, final Shape shape, final boolean singleton) {
    super(offset);
    mSingleton = singleton;
    mN = offset - 1;
    mRule = rule;
    mShape = shape;
  }

  private boolean allowed(final int a, final int b, final int step) {
    switch (mRule) {
      case COPRIME:
        return Functions.GCD.i(a, b) == 1;
      case COMMON_FACTOR:
        return Functions.GCD.i(a, b) > 1;
      case NO_DIVISOR:
        return a % b != 0;
      case INCOMPARABLE:
        return a % b != 0 && b % a != 0;
      case SMALL_STEP:
        return Math.abs(a - b) <= 1;
      default:
        return Math.abs(a - b) == step;
    }
  }

  private void count(final int limit, final int step) {
    final int[][] edges = new int[limit + 1][];
    final int[] ends = new int[limit];
    for (int a = 1; a <= limit; ++a) {
      int size = 0;
      for (int b = 1; b <= limit - a; ++b) {
        if (allowed(a, b, step)) {
          ends[size++] = b;
        }
      }
      edges[a] = Arrays.copyOf(ends, size);
    }
    // Paths are indexed by their weight and last part. Clear entries as
    // they are consumed so the storage can be reused for each first part.
    final Z[][] paths = new Z[limit + 1][limit + 1];
    for (int first = 1; first <= limit; ++first) {
      if (edges[first].length == 0 && mRule == Rule.SAME_STEP) {
        continue;
      }
      paths[first][first] = Z.ONE;
      for (int s = first; s <= limit; ++s) {
        Z total = Z.ZERO;
        for (int last = (first - 1) % step + 1; last <= s; last += step) {
          final Z ways = paths[s][last];
          if (ways != null) {
            paths[s][last] = null;
            // Singletons for SAME_STEP are included with the constant words.
            if ((s != first || mRule != Rule.SAME_STEP) && (mShape == Shape.LINEAR || allowed(last, first, step))) {
              total = total.add(ways);
            }
            for (final int b : edges[last]) {
              if (s + b > limit) {
                break;
              }
              final Z prev = paths[s + b][b];
              paths[s + b][b] = prev == null ? ways : prev.add(ways);
            }
          }
        }
        mCounts[s] = mCounts[s].add(mShape == Shape.NECKLACE ? total.multiply(first) : total);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      final int limit = mN + mN / 5 + 1;
      mCounts = new Z[limit + 1];
      Arrays.fill(mCounts, Z.ZERO);
      for (int step = 1; step <= (mRule == Rule.SAME_STEP ? limit - 2 : 1); ++step) {
        count(limit, step);
      }
    }
    if (mN == 0) {
      return Z.ONE;
    }
    Z result = mCounts[mN];
    if (mShape == Shape.NECKLACE) {
      // The sum of first parts over the distinct rotations of a word
      // is the weight of its primitive period. Restore repetitions by
      // summing phi(d) over the divisors of the repetition count.
      for (int d = 2; d <= mN; ++d) {
        if (mN % d == 0) {
          result = result.add(mCounts[mN / d].multiply(Functions.PHI.l(d)));
        }
      }
      result = result.divide(mN);
    }
    if (mSingleton && !allowed(mN, mN, 1) && mRule != Rule.SAME_STEP && mShape != Shape.LINEAR) {
      return result.add(1);
    }
    return mRule == Rule.SAME_STEP ? result.add(Functions.SIGMA0.z(mN)) : result;
  }
}
