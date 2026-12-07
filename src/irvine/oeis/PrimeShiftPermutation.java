package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a064.A064989;

/**
 * Permutations from recursively raising and lowering prime indices.
 * @author Gregory Morse
 */
public class PrimeShiftPermutation extends CachedSequence {

  private final A003961 mRaise = new A003961();
  private final A064989 mLower = new A064989();
  private final boolean mForward;
  private final boolean mShiftEven;

  /**
   * Construct a permutation.
   * @param forward true to apply the forward prime shift
   * @param shiftEven true to shift both branches rather than just the odd branch
   */
  protected PrimeShiftPermutation(final boolean forward, final boolean shiftEven) {
    super(1);
    mForward = forward;
    mShiftEven = shiftEven;
  }

  @Override
  protected Z compute(final Z n) {
    if (Z.ONE.equals(n)) {
      return Z.ONE;
    }
    if (n.isEven() && !mShiftEven) {
      return a(n.divide2()).multiply2();
    }
    if (mForward) {
      final Z smaller = a(n.divide2());
      return n.isEven() ? mRaise.a(smaller).add(1) : mRaise.a(smaller.add(1));
    }
    return n.isEven() ? a(mLower.a(n.subtract(1))).multiply2()
      : a(mLower.a(n).subtract(1)).multiply2().add(1);
  }
}
