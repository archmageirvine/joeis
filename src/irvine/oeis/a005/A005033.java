package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001764;

/**
 * A005033 Number of nonequivalent dissections of a polygon into n quadrilaterals by nonintersecting diagonals rooted at a cell up to rotation.
 * @author Sean A. Irvine
 */
public class A005033 extends A001764 {

  /** Construct the sequence. */
  public A005033() {
    super(1);
  }

  // Lagrange inversion for T = 1 + x T^3: coefficient of x^n in T^r.
  static Z trees(final long n, final int r) {
    return n < 0 ? Z.ZERO : Binomial.binomial(3 * n + r, n).multiply(r).divide(3 * n + r);
  }

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    final long k = n - 1;
    final Z a = trees(k, 4);
    final Z b = (k & 1) == 0 ? trees(k / 2, 2) : Z.ZERO;
    final Z c = (k & 3) == 0 ? trees(k / 4, 1) : Z.ZERO;
    return a.add(b).add(c.multiply2()).divide(4);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
