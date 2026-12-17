package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a002.A002293;

/**
 * A005037 Number of nonequivalent dissections of a polygon into n pentagons by nonintersecting diagonals rooted at a cell up to rotation.
 * @author Sean A. Irvine
 */
public class A005037 extends A002293 {

  /** Construct the sequence. */
  public A005037() {
    super(1);
  }

  // Lagrange inversion for T = 1 + x T^4: coefficient of x^n in T^r.
  static Z trees(final long n, final int r) {
    return n < 0 ? Z.ZERO : Binomial.binomial(4 * n + r, n).multiply(r).divide(4 * n + r);
  }

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    final long k = n - 1;
    final Z a = trees(k, 5);
    final Z b = k % 5 == 0 ? trees(k / 5, 1).multiply(4) : Z.ZERO;
    return a.add(b).divide(5);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
