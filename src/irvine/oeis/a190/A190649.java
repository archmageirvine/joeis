package irvine.oeis.a190;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A190649 Continued fraction expansion of the constant A153387.
 * @author Gregory Morse
 */
public class A190649 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A190649() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Odd-indexed Fibonacci numbers at least double. The omitted
        // tail is below two units at the working precision, with less
        // than one further unit lost per division.
        final int guard = 32;
        final Z scale = Z.ONE.shiftLeft(guard - precision);
        Z sum = Z.ZERO;
        Z a = Z.ONE;
        Z b = Z.TWO;
        while (a.compareTo(scale) <= 0) {
          sum = sum.add(scale.divide(a));
          final Z next = b.multiply(3).subtract(a);
          a = b;
          b = next;
        }
        return sum.add(Z.ONE.shiftLeft(guard - 1)).shiftRight(guard);
      }
    });
  }
}
