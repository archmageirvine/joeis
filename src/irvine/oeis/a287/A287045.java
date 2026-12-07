package irvine.oeis.a287;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a062.A062980;

/**
 * A287045 a(n) is the number of size n affine closed terms of variable size 0.
 * @author Gregory Morse
 */
public class A287045 extends Sequence0 {

  private final A062980 mConnectedTerms = new A062980();
  private final List<Z> mCore = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // At t=0 the A287040 generating function is x/(1-x)^2 times H(x^2/(1-x)^3),
    // where H satisfies H=1+x*H^2+4*x*H+6*x^2*H' and has coefficients A062980.
    Z sum = Z.ZERO;
    for (int j = 0; 2 * j < mN; ++j) {
      if (j == mCore.size()) {
        mCore.add(mConnectedTerms.next());
      }
      sum = sum.add(mCore.get(j).multiply(Binomial.binomial(mN + (long) j, mN - 1L - 2L * j)));
    }
    return sum;
  }
}
