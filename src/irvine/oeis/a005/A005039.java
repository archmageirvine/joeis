package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.a002.A002293;

/**
 * A005039 Number of nonequivalent dissections of a polygon into n pentagons by nonintersecting diagonals rooted at a cell up to rotation and reflection.
 * @author Sean A. Irvine
 */
public class A005039 extends A002293 {

  /** Construct the sequence. */
  public A005039() {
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
    final Z a = A005037.trees(k, 5);
    final Z b = k % 5 == 0 ? A005037.trees(k / 5, 1).multiply(4) : Z.ZERO;
    // Each reflection fixes one side and exchanges two pairs of sides.
    final Z c = A005037.trees(k / 2, (k & 1) == 0 ? 2 : 4);
    return a.add(b).add(c.multiply(5)).divide(10);
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
