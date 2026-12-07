package irvine.oeis.transform;

import java.util.function.BiPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Integers with a prefix-closed restriction on their factorial-base digits.
 * @author Gregory Morse
 */
public class FactorialBaseRestrictedDigitsSequence extends AbstractSequence {

  private final BiPredicate<int[], Integer> mAccept;
  private boolean mZero;
  private int[] mDigits = new int[0];
  private int mPosition = -1;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param includeZero whether to include zero
   * @param accept predicate on the digits up to and including the given index, most significant first
   */
  public FactorialBaseRestrictedDigitsSequence(final int offset, final boolean includeZero,
      final BiPredicate<int[], Integer> accept) {
    super(offset);
    mZero = includeZero;
    mAccept = accept;
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      return Z.ZERO;
    }
    while (true) {
      if (mPosition < 0) {
        mDigits = new int[mDigits.length + 1];
        mPosition = 0; // The leading digit must be positive.
      }
      final int max = mDigits.length - mPosition;
      if (++mDigits[mPosition] > max) {
        --mPosition;
      } else if (mAccept.test(mDigits, mPosition)) {
        if (mPosition == mDigits.length - 1) {
          Z value = Z.ZERO;
          for (int k = 0; k < mDigits.length; ++k) {
            value = value.multiply(mDigits.length - k + 1L).add(mDigits[k]);
          }
          return value;
        }
        mDigits[++mPosition] = -1;
      }
    }
  }
}
