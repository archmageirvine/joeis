package irvine.oeis.recur;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts endofunctions up to selected symmetries of their input and output words.
 * @author Gregory Morse
 */
public class EndofunctionOrbits extends Sequence0 {

  private final boolean mRotate;
  private final boolean mReverse;
  private final boolean mTranslate;
  private final boolean mComplement;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param rotate allow cyclic shifts of the inputs
   * @param reverse allow reversal of the inputs
   * @param translate allow cyclic shifts of the output values
   * @param complement allow reversal of the output values
   */
  public EndofunctionOrbits(final boolean rotate, final boolean reverse, final boolean translate, final boolean complement) {
    mRotate = rotate;
    mReverse = reverse;
    mTranslate = translate;
    mComplement = complement;
  }

  // Sum the fixed-word counts over the output group for one input permutation.
  private Z fixedWords(final int cycles, final int oddCycles, final int cycleGcd) {
    final Z n = Z.valueOf(mN);
    final int shifts = mTranslate ? mN : 1;
    Z total = n.pow(cycles).multiply(mTranslate ? cycleGcd : 1);
    if (mComplement) {
      if (oddCycles == 0) {
        total = total.add(n.pow(cycles).multiply(shifts));
      } else if ((mN & 1) == 1) {
        total = total.add(n.pow(cycles - oddCycles).multiply(shifts));
      } else if (mTranslate) {
        // Exactly half the shifts give an even reflection constant, hence two fixed values.
        total = total.add(n.pow(cycles - oddCycles).shiftLeft(oddCycles).multiply(shifts / 2));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int shifts = mRotate ? mN : 1;
    Z total = Z.ZERO;
    for (int j = 0; j < shifts; ++j) {
      final int cycles = Functions.GCD.i(mN, j);
      final int length = mN / cycles;
      total = total.add(fixedWords(cycles, (length & 1) == 1 ? cycles : 0, length));
    }
    if (mReverse) {
      if ((mN & 1) == 1) {
        total = total.add(fixedWords(mN / 2 + 1, 1, 1).multiply(shifts));
      } else {
        final Z withoutFixed = fixedWords(mN / 2, 0, 2);
        total = total.add(mRotate
          ? withoutFixed.add(fixedWords(mN / 2 + 1, 2, 1)).multiply(mN / 2)
          : withoutFixed);
      }
    }
    return total.divide(shifts).divide(mReverse ? 2 : 1).divide(mTranslate ? mN : 1).divide(mComplement ? 2 : 1);
  }
}
