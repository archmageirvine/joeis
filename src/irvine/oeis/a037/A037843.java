package irvine.oeis.a037;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a059.A059119;

/**
 * A037843 Number of matrices with n columns whose rows do not cover each other; ordered antichains of subsets of an n-set.
 * @author Gregory Morse
 */
public class A037843 extends Sequence0 {

  private final A059119 mTriangle = new A059119();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    final int width = Binomial.binomial(mN, mN / 2).intValueExact();
    Z sum = Z.ZERO;
    for (int k = 0; k <= width; ++k) {
      sum = sum.add(mTriangle.next().multiply(Functions.FACTORIAL.z(k)));
    }
    return sum;
  }
}
