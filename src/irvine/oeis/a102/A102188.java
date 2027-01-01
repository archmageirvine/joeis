package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A102188 a(n) = Sum_{m=0..n} (-1)^m * binomial(n,m)*(1*3*5*...*(4m-1)).
 * @author Gregory Morse
 */
public class A102188 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z product = Z.ONE;
    Z sum = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      product = product.multiply(4L * k - 1).multiply(3 - 4L * k);
      sum = sum.add(Functions.BINOMIAL.z(mN, k).multiply(product));
    }
    return sum;
  }
}
