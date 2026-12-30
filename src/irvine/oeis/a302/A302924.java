package irvine.oeis.a302;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A302924 Central moments of a Fibonacci-geometric probability distribution.
 * @author Gregory Morse
 */
public class A302924 extends Sequence0 {

  private final List<Z> mMoments = new ArrayList<>();

  @Override
  public Z next() {
    // (4 - 2*exp(x) - exp(2*x)) * A(x) = exp(-4*x).
    final int n = mMoments.size();
    Z sum = Z.valueOf(-4).pow(n);
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(Z.ONE.shiftLeft(n - k).add(2)).multiply(mMoments.get(k)));
    }
    mMoments.add(sum);
    return sum;
  }
}
