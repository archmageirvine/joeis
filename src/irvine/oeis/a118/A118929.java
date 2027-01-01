package irvine.oeis.a118;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A118929 a(n) = Sum_{k=0..[n/2]} 2^(n-2*k-1)*C(n-1,2*k)*C(2*k,k)/(k+1)*a(k), with a(0)=1.
 * @author Gregory Morse
 */
public class A118929 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 0; 2 * k < n; ++k) {
      sum = sum.add(Functions.BINOMIAL.z(n - 1, 2 * k).multiply(Functions.CATALAN.z(k)).multiply(mA.get(k)).shiftLeft(n - 2 * k - 1));
    }
    mA.add(sum);
    return sum;
  }
}
