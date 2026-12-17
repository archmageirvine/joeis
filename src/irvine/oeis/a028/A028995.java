package irvine.oeis.a028;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.a006.A006571;

/**
 * A028995 Theta series of 10-d 11-modular Craig lattice A_10^(3).
 * @author Sean A. Irvine
 */
public class A028995 extends A028609 {

  private final A006571 mEta = new A006571();
  private final ArrayList<Z> mCoefficients = new ArrayList<>();
  private final A028609 mCube = new A028609() {
    @Override
    protected int power() {
      return 3;
    }
  };

  @Override
  protected int power() {
    return 5;
  }

  @Override
  public Z a(final long n) {
    // F^5 - 10 F^3 eta(q)^2 eta(q^11)^2, with the eta product starting at q.
    while (mCoefficients.size() < n) {
      mCoefficients.add(mEta.next());
    }
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mCoefficients.get(k).multiply(mCube.a(n - k - 1)));
    }
    return super.a(n).subtract(sum.multiply(10));
  }
}
