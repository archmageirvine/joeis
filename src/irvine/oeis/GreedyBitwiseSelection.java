package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Greedy integer sequences with bitwise restrictions on a term, its index or its prefix.
 * @author Gregory Morse
 */
public class GreedyBitwiseSelection extends AbstractSequence {

  /** Restriction checked before taking the least available term. */
  protected enum Rule {
    EDGE_XOR, INDEX_XOR, PREFIX_PRIME, PRIME_SUPERMASK, PREFIX_DIVISIBLE,
    OR_RUN_ONES, OR_RUN_ZEROS, EDGE_SHIFT_XOR, COVER_PARENT, INDEX_AND_SQUARE,
    EDGE_PRIME_XOR, EDGE_AND_SQUARE, PREFIX_SQUARE, EDGE_OR, EDGE_DISJOINT_COPRIME,
    EDGE_AND_PRIME, DISJOINT_PARENT, INDEX_DISJOINT_COPRIME, INDEX_PRIME_XOR,
    PREFIX_UNIQUE, INDEX_OR_PALINDROME, PRIME_SUBMASK, EDGE_AND_COMPARABLE,
    EDGE_AND_PREVIOUS, PAIR_XOR, PAIR_OR
  }

  private final Rule mRule;
  private final int mFirst;
  private final BitSet mUsed = new BitSet();
  private final Set<Long> mImages = new HashSet<>();
  private final List<Integer> mHistory = new ArrayList<>();
  private final Fast mPrime = new Fast();
  private final boolean mDistinct;
  private int mN;
  private int mLeast;
  private int mPrevious = 0;
  private int mPrefix = 0;
  private int mMask = 1;
  private int mForced = 0;

  /**
   * Construct the required greedy sequence.
   * @param offset first sequence index
   * @param minimum smallest allowed label
   * @param first forced initial label, or -1 if selected by the rule
   * @param rule bitwise restriction
   */
  protected GreedyBitwiseSelection(final int offset, final int minimum, final int first, final Rule rule) {
    super(offset);
    mN = offset;
    mLeast = minimum;
    mFirst = first;
    mRule = rule;
    mDistinct = rule != Rule.EDGE_SHIFT_XOR && rule != Rule.EDGE_OR;
  }

  private static boolean square(final int n) {
    final int r = (int) Math.sqrt(n);
    return r * r == n;
  }

  private static boolean oneRun(final int n) {
    return n != 0 && (n & (n + Integer.lowestOneBit(n))) == 0;
  }

  private boolean accept(final int k) {
    final int both = k & mPrevious;
    final int either = k | mPrevious;
    switch (mRule) {
      case EDGE_XOR:
        return !mImages.contains((long) (k ^ mPrevious));
      case INDEX_XOR:
        return !mImages.contains((long) (k ^ mN));
      case PREFIX_PRIME:
        return mPrime.isPrime(k ^ mPrefix);
      case PRIME_SUPERMASK:
        return mPrime.isPrime(k);
      case PREFIX_DIVISIBLE:
        return (k ^ mPrefix) % mN == 0;
      case OR_RUN_ONES:
        return oneRun(either);
      case OR_RUN_ZEROS:
        return oneRun((Integer.highestOneBit(either) - 1) & ~either);
      case EDGE_SHIFT_XOR:
        return !mImages.contains((2L * k) ^ mPrevious);
      case COVER_PARENT:
        return true;
      case INDEX_AND_SQUARE:
        return square(k & mN);
      case EDGE_PRIME_XOR:
        return mPrime.isPrime(k ^ mPrevious);
      case EDGE_AND_SQUARE:
        return square(both);
      case PREFIX_SQUARE:
        return square(k ^ mPrefix);
      case EDGE_OR:
        return !mImages.contains((long) either);
      case EDGE_DISJOINT_COPRIME:
        return both == 0 && Functions.GCD.i(k, mPrevious) == 1;
      case EDGE_AND_PRIME:
        return mPrime.isPrime(both);
      case DISJOINT_PARENT:
        return true;
      case INDEX_DISJOINT_COPRIME:
        return Functions.GCD.i(k, mN) == 1;
      case INDEX_PRIME_XOR:
        return mPrime.isPrime(k ^ mN);
      case PREFIX_UNIQUE:
        return !mImages.contains((long) (k ^ mPrefix));
      case INDEX_OR_PALINDROME:
        final int v = k | mN;
        return v == 0 || v == (Integer.reverse(v) >>> Integer.numberOfLeadingZeros(v));
      case EDGE_AND_COMPARABLE:
        return both == 0 || both == k || both == mPrevious;
      case EDGE_AND_PREVIOUS:
        return both == 0 || both == mPrevious;
      default:
        throw new IllegalStateException();
    }
  }

  private int parent() {
    return mHistory.get(mN / 2 - getOffset());
  }

  private int pair() {
    if ((mN & 1) != 0) {
      return mN == 1 ? 1 : mForced;
    }
    final int a = parent();
    for (int k = mLeast; ; k = mUsed.nextClearBit(Math.incrementExact(k))) {
      final int v = mRule == Rule.PAIR_XOR ? k ^ a : k | a;
      if (v != k && !mUsed.get(v)) {
        mForced = v;
        return k;
      }
    }
  }

  private int select() {
    if (mN == getOffset() && mFirst >= 0) {
      return mFirst;
    }
    if (mRule == Rule.PAIR_XOR || mRule == Rule.PAIR_OR) {
      return pair();
    }
    if (mRule == Rule.PRIME_SUBMASK) {
      mMask = Math.toIntExact(mPrime.nextPrime(mMask));
      int k = 0;
      do {
        k = (k - mMask) & mMask;
      } while (mUsed.get(k));
      return k;
    }
    if (mRule == Rule.PREFIX_SQUARE) {
      int best = -1;
      // XOR cannot change a bit beyond the largest bit of either operand.
      long bound = 1L << (Integer.SIZE - 1);
      for (long r = 0; r * r < bound; ++r) {
        final int k = (int) (r * r) ^ mPrefix;
        if (k >= mLeast && (best < 0 || k < best) && !mUsed.get(k)) {
          best = k;
          bound = 1L << (Integer.SIZE - Integer.numberOfLeadingZeros(best | mPrefix));
        }
      }
      if (best < 0) {
        throw new ArithmeticException("No unused square-XOR term fits in an int");
      }
      return best;
    }
    final int required = mRule == Rule.PRIME_SUPERMASK ? mN
        : mRule == Rule.COVER_PARENT && (mN & 1) == 0 ? parent() : 0;
    final int forbidden = mRule == Rule.DISJOINT_PARENT ? parent()
        : mRule == Rule.INDEX_DISJOINT_COPRIME ? mN
        : mRule == Rule.EDGE_DISJOINT_COPRIME ? mPrevious : 0;
    int k = mLeast;
    for (;;) {
      final int missing = required & ~k;
      if (missing != 0) {
        // Set the highest missing bit, then minimize the lower optional bits.
        k = (k & -Integer.highestOneBit(missing)) | required;
      }
      final int bad = k & forbidden;
      if (bad != 0) {
        final int step = Integer.lowestOneBit(bad);
        k = Math.addExact(k & -step, step);
      } else if ((!mDistinct || !mUsed.get(k)) && accept(k)) {
        return k;
      } else {
        k = Math.incrementExact(k);
      }
    }
  }

  @Override
  public Z next() {
    final int k = select();
    switch (mRule) {
      case EDGE_XOR:
      case EDGE_SHIFT_XOR:
      case EDGE_OR:
        if (mN != getOffset()) {
          mImages.add(mRule == Rule.EDGE_SHIFT_XOR ? (2L * k) ^ mPrevious
            : mRule == Rule.EDGE_OR ? (long) (k | mPrevious) : (long) (k ^ mPrevious));
        }
        break;
      case INDEX_XOR:
        mImages.add((long) (k ^ mN));
        break;
      case PREFIX_UNIQUE:
        mImages.add((long) (k ^ mPrefix));
        break;
      case COVER_PARENT:
      case DISJOINT_PARENT:
      case PAIR_XOR:
      case PAIR_OR:
        mHistory.add(k);
        break;
      default:
        break;
    }
    if (mDistinct) {
      mUsed.set(k);
      mLeast = mUsed.nextClearBit(mLeast);
    }
    mPrevious = k;
    mPrefix ^= k;
    ++mN;
    return Z.valueOf(k);
  }
}
