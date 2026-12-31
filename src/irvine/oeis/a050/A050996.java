package irvine.oeis.a050;

import java.util.Arrays;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A050996 Decimal expansion of R\u00e9nyi's parking constant.
 * @author Gregory Morse
 */
public class A050996 extends DecimalExpansionSequence {

  // H(x) = 1 + E[N(x)] is 1 on [0,1), 2 on [1,2), and
  // (x-1)H(x) = 2 integral_0^(x-1) H(t) dt for x > 1.
  private static final CR PARKING = new CR() {
    @Override
    protected Z approximate(final int precision) {
      final int bits = Math.max(32, -precision) + 64;
      final Z unit = Z.ONE.shiftLeft(bits);
      final Z[] h = new Z[bits + 1];
      Arrays.fill(h, Z.ZERO);
      h[0] = unit.multiply2();
      Z integral = unit;
      for (int n = 2; ; ++n) {
        // Taylor coefficients on [n,n+1] in y = 2(x-n)-1.
        // Integrate the previous interval and divide by 2n-1+y.
        Z center = integral.multiply(4);
        for (int k = 1; k < h.length; ++k) {
          final Z term = h[k - 1].multiply2().divide(k);
          center = center.signedAdd((k & 1) != 0, term);
          if ((k & 1) != 0) {
            integral = integral.add(term.divide2());
          }
        }
        Z prev = h[0];
        h[0] = center.divide(2L * n - 1);
        final Z mean = h[0].multiply2().divide(2L * n + 3);
        Z error = Z.ZERO;
        for (int k = 1; k < h.length; ++k) {
          final Z next = prev.multiply2().divide(k).subtract(h[k - 1]).divide(2L * n - 1);
          prev = h[k];
          h[k] = next;
          error = error.add((k == 1 ? next.subtract(mean.divide2()) : next).abs());
        }
        // Dvoretzky and Robbins: the range of H(x)/(x+1) on any
        // unit interval brackets the limit. Bound the variation by
        // summing absolute coefficients of H(x) - mean*(x+1).
        if (error.bitLength() < 56) {
          return scale(mean, -bits - precision);
        }
      }
    }
  };

  /** Construct the sequence. */
  public A050996() {
    super(0, PARKING);
  }
}
