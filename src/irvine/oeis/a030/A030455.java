package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.ShortScale;

/**
 * A030455 Numbers having the same number of digits as letters in their US English spelling.
 * @author Gregory Morse
 */
public class A030455 extends Sequence1 {

  private Z mLower = Z.ONE;
  private int mDigits = 1;

  private Z search(final int pos, final int remaining, final Z lower) {
    if (pos < 0) {
      return remaining == 0 ? Z.ZERO : null;
    }
    final Z unit = Z.TEN.pow(3 * pos);
    final Z[] qr = lower.divideAndRemainder(unit);
    final int start = qr[0].intValueExact();
    final int end = Z.TEN.pow(Math.min(3, mDigits - 3 * pos)).intValueExact();
    for (int k = start; k < end; ++k) {
      final int left = remaining - ShortScale.letters(k, pos);
      if (left == 0 || left >= 3) {
        final Z suffix = search(pos - 1, left, k == start ? qr[1] : Z.ZERO);
        if (suffix != null) {
          return unit.multiply(k).add(suffix);
        }
      }
    }
    return null;
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = search((mDigits - 1) / 3, mDigits, mLower);
      if (value != null) {
        mLower = value.add(1);
        return value;
      }
      mLower = Z.TEN.pow(mDigits++);
    }
  }
}
