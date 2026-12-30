package irvine.oeis.a229;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A229779 Decimal expansion of Quet's constant, the self-generating continued fraction with first term 1.
 * @author Gregory Morse
 */
public class A229779 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A229779() {
    this(CR.ONE);
  }

  protected A229779(final CR seed) {
    super(1, new CR() {
      @Override
      protected Z approximate(final int precision) {
        for (int bits = Math.max(0, -precision) + 32; ; bits += 32) {
          final Z unit = Z.ONE.shiftLeft(bits);
          final Z cube = Z.ONE.shiftLeft(3 * bits);
          Z lo = seed.getApprox(-bits).subtract(1);
          Z hi = lo.add(2);
          Z a = Z.ZERO;
          Z b = Z.ZERO;
          Z c = unit;
          Z d = unit;
          // The next partial quotient is the current convergent. Bound
          // its denominator Q and the signed increment 1/(Q * Qprev).
          for (boolean add = true; ; add = !add) {
            final Z lower = a.add(lo.multiply(c).shiftRight(bits));
            final Z upper = b.add(hi.multiply(d).shiftRight(bits)).add(1);
            final Z min = cube.divide(d.multiply(upper));
            final Z max = cube.divide(c.multiply(lower)).add(1);
            final Z left = add ? lo : lo.subtract(max);
            final Z right = add ? hi.add(max) : hi;
            // Consecutive convergents bracket the limit.
            if (max.equals(Z.ONE)) {
              final Z x = scale(left, -bits - precision);
              if (x.equals(scale(right, -bits - precision))) {
                return x;
              }
              break;
            }
            lo = add ? lo.add(min) : left;
            hi = add ? right : hi.subtract(min);
            a = c;
            b = d;
            c = lower;
            d = upper;
          }
        }
      }
    });
  }
}
