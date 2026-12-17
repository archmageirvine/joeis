package irvine.oeis.a276;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A276371 Expansion of e.g.f. exp(x/2)/(2 - exp(2*x))^(1/4).
 * @author Georg Fischer
 */
public class A276371 extends Sequence0 {

  private final ArrayList<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    // (2 - exp(2x)) F'(x) = F(x), with F(0) = 1.
    final int n = mA.size() - 1;
    Z sum = n < 0 ? Z.ONE : mA.get(n);
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(mA.get(n + 1 - k)).shiftLeft(k));
    }
    mA.add(sum);
    return sum;
  }
}
