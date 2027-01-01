package irvine.oeis.a322;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322189 G.f. A(x) satisfies: A(x)^2 + A(x) - 1 = Sum_{n&gt;=0} binomial(3*n,n)^2 * x^n.
 * @author Gregory Morse
 */
public class A322189 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = Functions.BINOMIAL.z(3L * n, n).square();
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(mA.get(k).multiply(mA.get(n - k)));
    }
    if (n > 0) {
      sum = sum.divide(3);
    }
    mA.add(sum);
    return sum;
  }
}
