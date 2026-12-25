package irvine.oeis.triangle;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a006.A006842;

/**
 * Cellwise transforms of the rows of the Farey array.
 * @author Gregory Morse
 */
public class FareyRowCells extends A006842 {
  private final int mMode;
  private int mOrder = 0;
  private Z mFactorial = Z.ONE;

  /**
   * Choose the cell transform.
   * @param mode transform selector
   */
  protected FareyRowCells(final int mode) {
    mMode = mode;
  }

  @Override
  protected void step() {
    super.step();
    ++mOrder;
    if (mMode == 0) {
      mFactorial = mFactorial.multiply(mOrder);
      // The first positive fraction in a later row yields the preceding factorial.
      mTerms.subList(0, mOrder == 1 ? 1 : 2).clear();
    } else if (mMode == 4) {
      for (int k = 0; k + 1 < mTerms.size(); ++k) {
        mTerms.set(k, new Q(mTerms.get(k).den().multiply(mTerms.get(k + 1).den())));
      }
      mTerms.remove(mTerms.size() - 1);
    }
  }

  @Override
  protected Z select(final Q q) {
    switch (mMode) {
      case 0:
        return mFactorial.divide(q.den()).multiply(q.num());
      case 1:
        return q.num().add(q.den());
      case 2:
        return q.den().subtract(q.num());
      case 3:
        return Z.valueOf(mOrder).divide(q.den());
      default:
        return q.num();
    }
  }
}
