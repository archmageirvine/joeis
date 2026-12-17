package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.a001.A001764;

/**
 * A005035 Number of nonequivalent dissections of a polygon into n quadrilaterals by nonintersecting diagonals rooted at a cell up to rotation and reflection.
 * @author Sean A. Irvine
 */
public class A005035 extends A001764 {

  /** Construct the sequence. */
  public A005035() {
    super(1);
  }

  private long mN = 0;

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    final long k = n - 1;
    final Z a = A005033.trees(k, 4);
    final Z b = (k & 1) == 0 ? A005033.trees(k / 2, 2) : Z.ZERO;
    final Z c = (k & 3) == 0 ? A005033.trees(k / 4, 1) : Z.ZERO;
    // With U = T(x^2), 1 - x^2 U^2 = 1/U, so U/(1-xU)^2 = U^3 (1+xU)^2.
    final long h = k / 2;
    final Z d = (k & 1) == 0 ? A005033.trees(h, 3).add(A005033.trees(h - 1, 5)) : A005033.trees(h, 4).multiply2();
    return a.add(b.multiply(3)).add(c.add(d).multiply2()).divide(8);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
