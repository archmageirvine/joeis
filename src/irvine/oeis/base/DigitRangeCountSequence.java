package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Number of occurrences of a digit from zero through each supplied bound.
 * @author Gregory Morse
 */
public class DigitRangeCountSequence extends SimpleTransformSequence {
  /**
   * Construct the sequence.
   * @param bounds inclusive nonnegative upper bounds
   * @param base digit base
   * @param digit digit to count
   */
  protected DigitRangeCountSequence(final Sequence bounds, final int base, final int digit) {
    super(bounds, n -> count(n, base, digit));
  }

  private static Z count(final Z n, final int base, final int digit) {
    final Z radix = Z.valueOf(base);
    Z total = digit == 0 ? Z.ONE : Z.ZERO; // the representation of zero
    Z place = Z.ONE;
    Z lower = Z.ZERO;
    Z rest = n;
    while (!rest.isZero()) {
      final Z[] qr = rest.divideAndRemainder(radix);
      final int current = qr[1].intValueExact();
      // A zero in the first position is never written.
      if (digit != 0 || !qr[0].isZero()) {
        final Z cycles = digit == 0 ? qr[0].subtract(1) : qr[0];
        total = total.add(cycles.multiply(place));
        if (current > digit) {
          total = total.add(place);
        } else if (current == digit) {
          total = total.add(lower).add(1);
        }
      }
      lower = lower.add(place.multiply(current));
      place = place.multiply(base);
      rest = qr[0];
    }
    return total;
  }
}
