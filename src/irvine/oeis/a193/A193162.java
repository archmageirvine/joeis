package irvine.oeis.a193;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A193162 E.g.f. A(x) satisfies: A'(x) = 1 + A(x*exp(x)).
 * @author Gregory Morse
 */
public class A193162 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(Z.valueOf(k).pow(n - k)).multiply(mA.get(k - 1)));
    }
    mA.add(sum);
    return sum;
  }
}
