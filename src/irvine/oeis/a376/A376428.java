package irvine.oeis.a376;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A376428 Numbers k that occur as shorter legs of Pythagorean triangles with Pythagorean primes A002144 as hypotenuses.
 * @author Gregory Morse
 */
public class A376428 extends FilterNumberSequence {

  // If k is a leg and h the hypotenuse, then (h-b)(h+b) = k^2.
  private static boolean accepts(final long k, final boolean shorter, final boolean longer) {
    if ((k & 3) == 2) {
      return false;
    }
    final Z leg = Z.valueOf(k);
    final Z square = leg.square();
    boolean needShort = shorter;
    boolean needLong = longer;
    for (final Z d : Jaguar.factor(k).square().divisors()) {
      if (d.compareTo(leg) < 0) {
        final Z diff = square.divide(d).subtract(d);
        if (diff.isEven()) {
          final Z b = diff.divide2();
          final boolean small = b.compareTo(leg) > 0;
          if ((small ? needShort : needLong) && b.add(d).isProbablePrime()) {
            if (small) {
              needShort = false;
            } else {
              needLong = false;
            }
            if (!needShort && !needLong) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param shorter require a triangle with this as shorter leg
   * @param longer require a triangle with this as longer leg
   */
  protected A376428(final boolean shorter, final boolean longer) {
    super(1, 3, k -> accepts(k, shorter, longer));
  }

  /** Construct the sequence. */
  public A376428() {
    this(true, false);
  }
}
