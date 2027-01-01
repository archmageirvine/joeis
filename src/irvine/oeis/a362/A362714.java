package irvine.oeis.a362;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A362714 a(0) = 1 and a(n) = 2^(n-1)*Product_{j=1..n} (4*j - 3)^2 - Sum_{m=1..n-1} binomial(2*n, 2*m)*a(m)*a(n-m)/2 for n &gt; 0.
 * @author Gregory Morse
 */
public class A362714 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = Z.ONE;
    if (n > 0) {
      mProduct = mProduct.multiply(4L * n - 3);
      sum = mProduct.square().shiftLeft(n);
      for (int k = 1; k < n; ++k) {
        sum = sum.subtract(Functions.BINOMIAL.z(2L * n, 2L * k).multiply(mA.get(k)).multiply(mA.get(n - k)));
      }
      sum = sum.divide2();
    }
    mA.add(sum);
    return sum;
  }
}
