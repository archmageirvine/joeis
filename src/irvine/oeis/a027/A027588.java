package irvine.oeis.a027;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A027588 Sequence satisfies T^2(a)=a, where T is defined below.
 * @author Sean A. Irvine
 */
public class A027588 extends Sequence0 {

  private Polynomial<Z> mA = Polynomial.create(0, 1, 2, 3);
  private int mN = 0;

  static Polynomial<Z> specialPartitionTransform(final Polynomial<Z> a, final int n) {
    return A027584.specialPartitionTransform(a, n, 3);
  }

  @Override
  public Z next() {
    if (++mN > mA.degree()) {
      mA = specialPartitionTransform(specialPartitionTransform(mA, mN + 1), mN);
    }
    return mA.coeff(mN);
  }
}
