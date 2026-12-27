package irvine.oeis.a061;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A061188 Triangle of coefficients of polynomials (rising powers) useful for convolutions of A000032(n+1), n &gt;= 0 (Lucas numbers).
 * @author Gregory Morse
 */
public class A061188 extends Triangle {

  private final int mD;
  private final boolean mFirst;

  /**
   * Construct one component of the Lucas convolution polynomials.
   * @param d recurrence coefficient
   * @param first select the shifted component
   */
  protected A061188(final int d, final boolean first) {
    mD = d;
    mFirst = first;
  }

  /** Construct the sequence. */
  public A061188() {
    this(1, true);
  }

  private Z u(final int k) {
    return mD == 1 ? Functions.FIBONACCI.z(k) : Functions.PELL.z(k);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // At a pole 1/r, r^2 = d*r+1, the generating function is
    // r/(d*w) * (1+2z)/(1+z), w=1-r*x, z=(d-r)*w/(2*r-d).
    // Expand the (n+1)-st power at this pole and its conjugate.
    final Z disc = Z.valueOf(mD * mD + 4);
    Z sum = Z.ZERO;
    Z prev = Z.ZERO;
    Z c = Z.ONE;
    Z falling = Z.ONE;
    for (int j = 0; j <= n - k; ++j) {
      final int h = n - j;
      // r^h = a + b*r. Odd j requires another factor d-2r.
      final Z a = h == 0 ? Z.ONE : u(h - 1);
      final Z b = u(h);
      final Z factor;
      if ((j & 1) == 0) {
        factor = mFirst ? b : a;
      } else {
        factor = mFirst ? a.multiply2().add(b.multiply(mD)).negate() : a.multiply(mD).subtract(b.multiply2());
      }
      final Z stirling = Functions.STIRLING1.z(h + 1, k + 1).abs();
      sum = sum.add(c.multiply(falling).multiply(stirling).multiply(factor).multiply(disc.pow(h + j / 2)));
      // c = [z^j] ((1+2z)/(1+z))^(n+1).
      final Z next = c.multiply(n + 1L - 3L * j).subtract(prev.multiply(2L * j - 2)).divide(j + 1);
      prev = c;
      c = next;
      falling = falling.multiply(h);
    }
    return sum.divide(Z.valueOf(mD).pow(mFirst ? n + 1 : n));
  }
}
