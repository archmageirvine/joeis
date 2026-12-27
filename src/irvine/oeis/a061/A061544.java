package irvine.oeis.a061;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000169;

/**
 * A061544 Number of connected labeled graphs with n nodes and n+6 edges.
 * @author Sean A. Irvine
 */
public class A061544 extends A000169 {

  // E.g.f.: W6(x) = - 1/5806080*T(x)^6*( - 3669120 - 145514880*T(x) - 826813440*T(x)^2 - 160242624*T(x)^3 + 549065304*T(x)^4 - 1423242144*T(x)^5 + 1649073392*T(x)^6 - 1408032768*T(x)^7 + 881917344*T(x)^8 - 418233349*T(x)^9 + 147585749*T(x)^10 - 37755372*T(x)^11 + 6581528*T(x)^12 - 696620*T(x)^13 + 33000*T(x)^14)/(( - 1 + T(x))^18)

  private final Series<Z> mGf;
  private final long mDen;
  private int mN = 0;

  protected A061544(final long den, final int denPower, final int numPower, final long... coeffs) {
    mDen = den;
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Z[] num = new Z[coeffs.length];
    for (int k = 0; k < coeffs.length; ++k) {
      num[k] = Z.valueOf(coeffs[k]);
    }
    mGf = ring.divide(ring.shift(ring.create(num), numPower), ring.pow(ring.oneMinusXToTheN(1), denPower));
  }

  /** Construct the sequence. */
  public A061544() {
    this(5806080, 18, 6, 3669120, 145514880, 826813440, 160242624, -549065304, 1423242144, -1649073392, 1408032768, -881917344, 418233349, -147585749, 37755372, -6581528, 696620, -33000);
  }

  @Override
  public Z next() {
    // Lagrange inversion for T = x*exp(T):
    // n! [x^n] T^k = k * (n-1)! * n^(n-k) / (n-k)!.
    ++mN;
    Z scale = super.next();
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mGf.coeff(k).multiply(k).multiply(scale));
      scale = scale.multiply(mN - k).divide(mN);
    }
    return sum.divide(mDen);
  }
}
