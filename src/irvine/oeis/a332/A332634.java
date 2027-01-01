package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332634 Decimal expansion of arclength between (0,0) and (Pi/6,1/sqrt(3)) on y = tan x.
 * @author Gregory Morse
 */
public class A332634 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332634() {
    // Substitute t = sqrt(3) tan(x). Integrate sqrt(1+z+z^2/2)/(1+z)
    // from t=0 to 1 with z=t^2/3, and restore the constant factor.
    super(0, CR.valueOf(2).divide(3).sqrt().multiply(new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(0, -precision) + 16 + Integer.toBinaryString(Math.max(0, -precision)).length();
        final Z unit = Z.ONE.shiftLeft(bits);
        Z sum = unit;
        Z power = Z.ONE;
        Z prev = Z.ZERO;
        Z curr = Z.ONE;
        Z coeff = Z.ONE;
        // The square root is bounded by 2 on |z|=1, so the nth
        // coefficient after division is at most 2(n+1) in magnitude.
        for (int n = 1; n <= bits; ++n) {
          // Coefficients scaled by 4^n, from differentiating the square root.
          final Z next = curr.multiply(6L - 4L * n).add(prev.multiply(24L - 8L * n)).divide(n);
          prev = curr;
          curr = next;
          coeff = curr.subtract(coeff.multiply(4));
          power = power.multiply(12);
          sum = sum.add(coeff.shiftLeft(bits).divide(power.multiply(2L * n + 1)));
        }
        final int shift = bits + precision;
        return sum.add(Z.ONE.shiftLeft(shift - 1)).shiftRight(shift);
      }
    }));
  }
}
