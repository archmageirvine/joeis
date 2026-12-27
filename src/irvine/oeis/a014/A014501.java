package irvine.oeis.a014;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A014501 Number of graphs with loops, having unlabeled (non-isolated) nodes and n labeled edges.
 * @author Sean A. Irvine
 */
public class A014501 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ArrayList<Z> mB = new ArrayList<>();
  private Polynomial<Z> mP = RING.one();

  @Override
  public Z next() {
    // Use Poisson(1) moments to evaluate exp(x/2)*E[(1+x)^(K*(K+1)/2)].
    final int n = mB.size();
    if (n > 0) {
      mP = RING.multiply(mP, Polynomial.create(-2L * (n - 1), 1, 1));
    }
    Z b = Z.ZERO;
    for (int k = 0; k <= mP.degree(); ++k) {
      b = b.add(mP.coeff(k).multiply(Functions.BELL.z(k)));
    }
    mB.add(b);
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      sum = sum.add(Binomial.binomial(n, j).multiply(mB.get(j)));
    }
    return sum.shiftRight(n);
  }
}
