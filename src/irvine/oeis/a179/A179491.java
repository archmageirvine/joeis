package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A179491 L.g.f.: G(x) = exp( Sum_{n&gt;=1} a(n)*x^n/n ) where G(x) = exp( Sum_{n&gt;=1} G(a(n)*x^n)*x^n/n ).
 * @author Gregory Morse
 */
public class A179491 extends Sequence1 {

  private final List<Z> mG = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO));

  @Override
  public Z next() {
    final int n = mG.size();
    // In n [x^n] log G, the summand with index n contributes 1.
    Z a = Z.ONE;
    for (int k = 2; k <= n; ++k) {
      if (n % k == 0) {
        a = a.add(mG.get(k - 1).multiply(k).multiply(mA.get(n / k).pow(k - 1)));
      }
    }
    mA.add(a);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mA.get(k).multiply(mG.get(n - k)));
    }
    mG.add(sum.divide(n));
    return a;
  }
}
