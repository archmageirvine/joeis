package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Greedy binary sequences specified by restrictions from the preceding two terms.
 * @author Gregory Morse
 */
public class GreedyBitConflictSequence extends Sequence0 {

  /** Restriction on binary digits. */
  protected enum Rule {
    DISJOINT, KNIGHT, KNIGHT_FORBIDDEN
  }

  private final Rule mRule;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ZERO;
  private Z mPrevious = Z.ZERO;
  private Z mOlder = Z.ZERO;
  private int mSeeds = 0;

  /**
   * Construct the greedy bit sequence or its forbidden masks.
   * @param rule selection rule
   */
  protected GreedyBitConflictSequence(final Rule rule) {
    mRule = rule;
  }

  private static Z nextBlock(final Z n, final int bit) {
    return n.shiftRight(bit).add(1).shiftLeft(bit);
  }

  private Z candidate(final Z forbidden, final Z needed) {
    Z k = mLeast;
    while (true) {
      final int bad = k.and(forbidden).getLowestSetBit();
      if (bad >= 0) {
        // All smaller numbers in the same bit block contain this bit.
        k = nextBlock(k, bad);
      } else if (needed != null && k.and(needed).isZero()) {
        // No required bit changes before the first required bit's block ends.
        k = nextBlock(k, needed.getLowestSetBit());
      } else if (mUsed.contains(k)) {
        k = k.add(1);
      } else {
        return k;
      }
    }
  }

  @Override
  public Z next() {
    final Z forbidden;
    final Z k;
    if (mRule == Rule.DISJOINT) {
      forbidden = mPrevious;
      k = mSeeds < 3 ? Z.valueOf(mSeeds++) : candidate(forbidden, mOlder.andNot(forbidden));
    } else {
      forbidden = mPrevious.shiftLeft(2).or(mPrevious.shiftRight(2)).or(mOlder.shiftLeft(1)).or(mOlder.shiftRight(1));
      k = candidate(forbidden, null);
    }
    mUsed.add(k);
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mOlder = mPrevious;
    mPrevious = k;
    return mRule == Rule.KNIGHT_FORBIDDEN ? forbidden : k;
  }
}
