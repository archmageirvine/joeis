package irvine.oeis.a229;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A229981 Decimal expansion of the lower limit of the convergents of the continued fraction [1, 1/2, 1/4, 1/8, ... ].
 * @author Gregory Morse
 */
public class A229981 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A229981() {
    this(1, 2, 0, true);
  }

  protected A229981(final int offset, final int base, final int start, final boolean odd) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Same-parity convergents differ by x(k)/(Q(k) Q(k-2)) in magnitude.
        // The unscaled denominators stay at least 1/4 in absolute value:
        // for base -2, odd Q decrease by at most (1/2+1/8+...)/3 in total.
        final int bits = Math.max(0, -precision);
        final int n = bits + 8 + ((bits & 1) == (odd ? 1 : 0) ? 0 : 1);
        Z p = Z.ONE;
        Z q = Z.ZERO;
        for (int k = start + n - 1; k >= start; --k) {
          final Z b = Z.valueOf(base).pow(k);
          final Z t = p.add(q.multiply(b));
          q = p.multiply(b);
          p = t;
        }
        final Z den = q.abs().shiftLeft(Math.max(0, precision));
        return p.abs().shiftLeft(bits).add(den.divide2()).divide(den);
      }
    });
  }
}
