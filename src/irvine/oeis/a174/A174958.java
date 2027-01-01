package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A174958 a(n)=Sum((A008292(n - j, j) - C(n - j - 1, j))/2, j=0, [(n - 1)/2]).
 * @author Gregory Morse
 */
public class A174958 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int j = 0; 2 * j < mN; ++j) {
      sum = sum.add(Functions.EULERIAN1.z(mN - j, j)).subtract(Functions.BINOMIAL.z(mN - j - 1, j));
    }
    return sum.divide2();
  }
}
