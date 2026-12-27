package irvine.oeis.a006;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006846 Hammersley's polynomial p_n(1).
 * @author Sean A. Irvine
 */
public class A006846 extends Sequence0 {

  // Multiply the e.g.f. by cos(x) after scaling x by 2:
  // cos(x) * Sum 4^k a(k) x^(2k)/(2k)! = cosh(sqrt(3) x).
  private final List<Z> mScaled = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mScaled.size();
    Z sum = Z.THREE.pow(n);
    for (int k = 0; k < n; ++k) {
      sum = sum.signedAdd(((n - k) & 1) != 0, Binomial.binomial(2L * n, 2L * k).multiply(mScaled.get(k)));
    }
    mScaled.add(sum);
    return sum.shiftRight(2L * n);
  }
}
