package irvine.oeis.a122;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A122165 Continued fraction expansion of constant x = Sum_{n&gt;=0} 1/5^(2^n).
 * @author Gregory Morse
 */
public class A122165 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A122165() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Keep the partial sum over the common denominator 5^(2^k).
        // Once the next denominator exceeds three times the scale, the tail
        // is smaller than half a unit, so one rounding suffices.
        final Z scale = CR.ONE.getApprox(precision);
        Z num = Z.ONE;
        Z den = Z.FIVE;
        Z next = den.square();
        while (next.compareTo(scale.multiply(3)) <= 0) {
          num = num.multiply(den).add(1);
          den = next;
          next = next.square();
        }
        return num.multiply(scale).add(den.divide2()).divide(den);
      }
    });
  }
}
