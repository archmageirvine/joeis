package irvine.oeis.recur;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Columns of greedy complementary systems with an index-dependent lower bound.
 * @author Gregory Morse
 */
public class GreedyComplementaryRows extends AbstractSequence {
  private final int mMode;
  private final int mColumn;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mA;
  private Z mB;
  private long mN = -1;

  /**
   * Choose a greedy system and column.
   * @param mode system selector
   * @param column zero-based column
   */
  protected GreedyComplementaryRows(final int mode, final int column) {
    super(mode == 4 ? 1 : 0);
    mMode = mode;
    mColumn = column;
  }

  private Z reserve(final Z t) {
    mUsed.add(t);
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return t;
  }

  private Z take(final Z minimum) {
    Z value = minimum.max(mLeast);
    while (mUsed.contains(value)) {
      value = value.add(1);
    }
    return reserve(value);
  }

  @Override
  public Z next() {
    final Z previous = mA;
    ++mN;
    final Z c;
    if (mN == 0 && mMode < 3) {
      mA = reserve(Z.ONE);
      mB = reserve(Z.TWO);
      c = reserve(Z.THREE);
    } else {
      mA = take(mLeast);
      switch (mMode) {
        case 1:
          mB = take(previous.add(mN));
          c = reserve(mA.add(mB));
          break;
        case 2:
          mB = take(mA.add(mB));
          c = reserve(mA.add(mB.multiply2()));
          break;
        case 3:
          mB = take(mA.add(mN + 2));
          c = reserve(mA.add(mB));
          break;
        default:
          mB = reserve(Z.valueOf(mN + 1).multiply(5).subtract(mA));
          c = Z.ZERO;
          break;
      }
    }
    return mColumn == 0 ? mA : mColumn == 1 ? mB : c;
  }
}
