package irvine.oeis.a084;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A084945 Decimal expansion of Golomb-Dickman constant.
 * @author Gregory Morse
 */
public class A084945 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A084945() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Integrate f(x) = exp(-x + Ei(-x)), satisfying
        // x*f'(x) = (exp(-x) - x)*f(x), f'(0) = exp(gamma).
        final int bits = Math.max(0, -precision) + 32;
        final int p = bits + 96;
        final Z unit = Z.ONE.shiftLeft(p);
        final Z[] a = new Z[(bits + 112) / 2 + 1];
        final Z[] b = new Z[a.length];
        Z x = Z.ZERO;
        Z sum = Z.ZERO;
        Z value = Z.ZERO;
        // Beyond bits the integral is bounded by exp(-bits).
        while (x.compareTo(unit.multiply(bits)) < 0) {
          // Taylor series in t on [0,1] at x+h*t. At 0, f is entire
          // and bounded by 2^90 on |t|=4. Thereafter h=x/8 keeps
          // Re(x+h*t)>=x/2 there, so |f| <= exp(E1(1/2)) < 2.
          final boolean first = x.isZero();
          final Z h = first ? unit : x.shiftRight(3);
          b[0] = CR.valueOf(x.negate()).shiftRight(p).exp().getApprox(-p);
          for (int k = 1; k < b.length; ++k) {
            b[k] = b[k - 1].multiply(h).shiftRight(p).divide(k).negate();
          }
          b[0] = b[0].subtract(x);
          b[1] = b[1].subtract(h);
          a[0] = value;
          Z area = value;
          for (int k = 1; k < a.length; ++k) {
            if (first && k == 1) {
              a[k] = CR.GAMMA.exp().getApprox(-p);
            } else {
              final int m = first ? k : k - 1;
              Z t = Z.ZERO;
              for (int j = first ? 1 : 0; j <= m; ++j) {
                t = t.add(b[j].multiply(a[m - j]));
              }
              final Z scaled = t.shiftRight(p);
              a[k] = first ? scaled.divide(k - 1) : scaled.subtract(a[m].multiply(m)).multiply(h).divide(x).divide(k);
            }
            value = value.add(a[k]);
            area = area.add(a[k].divide(k + 1));
          }
          sum = sum.add(h.multiply(area).shiftRight(p));
          x = x.add(h);
        }
        return sum.shiftRight(p + precision - 1).add(1).shiftRight(1);
      }
    });
  }
}
