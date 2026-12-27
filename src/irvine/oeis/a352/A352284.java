package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a350.A350462;

/**
 * A352284 a(n) is 2^(2*n) times the derivative of order 2*n of the logarithm of I_0(x) (the modified Bessel function of the first kind of order zero) evaluated at zero.
 * @author Gregory Morse
 */
public class A352284 extends Sequence0 {

  private final A350462 mBell = new A350462();
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    ++mN;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.signedAdd((k & 1) != 0, mBell.get(mN, k).multiply(Functions.FACTORIAL.z(k - 1)));
    }
    return sum;
  }
}
