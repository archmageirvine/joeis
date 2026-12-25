package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Complementary recurrences that choose the least-unused term before computing the other column.
 * @author Gregory Morse
 */
public class ComplementFirstRecurrence extends Sequence0 {
  private final int mMode;
  private final boolean mComplement;
  private final List<Z> mB = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mA;
  private Z mLeast = Z.ONE;
  private Z mSum;
  private Z mAlternating;
  private int mN = -1;

  /**
   * Choose the recurrence and its output.
   * @param mode recurrence selector
   * @param complement whether to return the least-unused terms
   */
  protected ComplementFirstRecurrence(final int mode, final boolean complement) {
    mMode = mode;
    mComplement = complement;
  }

  @Override
  public Z next() {
    final Z b;
    if (++mN == 0) {
      mA = mMode == 9 ? Z.TWO : Z.ONE;
      b = mMode == 9 ? Z.ONE : Z.TWO;
      mUsed.add(b);
      mSum = b;
      mAlternating = b;
      mB.add(b);
    } else {
      while (mUsed.remove(mLeast)) {
        mLeast = mLeast.add(1);
      }
      b = mLeast;
      mLeast = mLeast.add(1);
      mB.add(b);
      mSum = mSum.add(b);
      mAlternating = b.subtract(mAlternating);
      switch (mMode) {
        case 6:
          mA = mA.multiply(3).add(mAlternating);
          break;
        case 7:
          mA = mA.multiply2().add(mAlternating).add(b);
          break;
        case 8:
          mA = mA.add(mSum);
          break;
        default:
          mA = b.add(mB.get(mN / 2));
          break;
      }
    }
    mUsed.add(mA);
    return mComplement ? b : mA;
  }
}
