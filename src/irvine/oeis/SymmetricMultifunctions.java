package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.transform.SelfEulerSequence;

/**
 * Free pure symmetric multifunctions on one atom by number of positions.
 * @author Gregory Morse
 */
public class SymmetricMultifunctions extends SelfEulerSequence {

  private final boolean mEmpty;
  private final boolean mUnitary;

  /**
   * Construct the sequence.
   * @param empty allow empty expressions
   * @param unitary allow unitary parts
   */
  public SymmetricMultifunctions(final boolean empty, final boolean unitary) {
    super(1);
    mEmpty = empty;
    mUnitary = unitary;
  }

  @Override
  protected Z advance() {
    if (mN == 1) {
      return Z.ONE;
    }
    Z sum = mEmpty ? mAs.get(mN - 1) : Z.ZERO;
    for (int j = 1; j < mN - 1; ++j) {
      final Z choices = mUnitary ? mBs.get(j) : mBs.get(j).subtract(mAs.get(j));
      sum = sum.add(mAs.get(mN - 1 - j).multiply(choices));
    }
    return sum;
  }
}
