package irvine.oeis.recur;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * One column of a system of complementary sequences of positive integers.
 * Each choice is reserved before the next column is computed.
 * @author Gregory Morse
 */
public class ComplementaryColumns extends Sequence0 {

  /** Rules for constructing a row. */
  public enum Rule {
    /** Use the previous a+c for b. */
    PREVIOUS_SUM,
    /** Require b at least a+2 and subtract 2 from the sum. */
    GAP_TWO,
    /** Three least unused numbers and their sum. */
    THREE,
    /** Require b at least a+n+1 after the initial row. */
    INDEX_GAP,
    /** Add the previous c to a to obtain b. */
    PREVIOUS_C,
    /** Four least unused numbers and their sum. */
    FOUR,
    /** Require a at least twice the previous b. */
    DOUBLE_PREVIOUS,
    /** Two least unused numbers followed by 2a+b. */
    DOUBLE_A,
    /** Two least unused numbers followed by a+2b. */
    DOUBLE_B
  }

  private final Rule mRule;
  private final int mColumn;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mA;
  private Z mB;
  private Z mC;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param rule system of equations
   * @param column zero-based column
   */
  protected ComplementaryColumns(final Rule rule, final int column) {
    mRule = rule;
    mColumn = column;
  }

  private Z take(final Z minimum) {
    Z v = minimum.max(mLeast);
    while (mUsed.contains(v)) {
      v = v.add(1);
    }
    return reserve(v);
  }

  private Z reserve(final Z v) {
    mUsed.add(v);
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return v;
  }

  @Override
  public Z next() {
    ++mN;
    final Z previous = mA;
    mA = take(mRule == Rule.DOUBLE_PREVIOUS && mN > 0 ? mB.multiply2() : mLeast);
    switch (mRule) {
      case PREVIOUS_SUM:
        mB = reserve(mN == 0 ? Z.TWO : previous.add(mC));
        break;
      case PREVIOUS_C:
        mB = reserve(mN == 0 ? Z.TWO : mA.add(mC));
        break;
      case INDEX_GAP:
        mB = take(mN == 0 ? mLeast : mA.add(mN + 1));
        break;
      case GAP_TWO:
        mB = take(mA.add(2));
        break;
      default:
        mB = take(mLeast);
        break;
    }

    final Z sum = mA.add(mB);
    switch (mRule) {
      case THREE:
      case FOUR:
        mC = take(mLeast);
        final Z d = mRule == Rule.FOUR ? take(mLeast) : Z.ZERO;
        final Z total = sum.add(mC).add(d);
        reserve(total);
        return (mRule == Rule.FOUR ? new Z[] {mA, mB, mC, d, total} : new Z[] {mA, mB, mC, total})[mColumn];
      case PREVIOUS_C:
        mC = take(mLeast);
        break;
      case PREVIOUS_SUM:
      case DOUBLE_A:
        mC = reserve(sum.add(mA));
        break;
      case DOUBLE_B:
        mC = reserve(sum.add(mB));
        break;
      case GAP_TWO:
        mC = reserve(sum.subtract(2));
        break;
      default:
        mC = reserve(sum);
        break;
    }

    return new Z[] {mA, mB, mC}[mColumn];
  }
}
