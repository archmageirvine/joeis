package irvine.oeis.a304;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a173.A173217;

/**
 * A304860 G.f. A(x) satisfies: x = Sum_{n&gt;=0} ( (1+x)^(n^2) - A(x)^n ) / 2^(n+1).
 * @author Gregory Morse
 */
public class A304860 extends Sequence0 {

  private final A173217 mSeq = new A173217();
  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mInverse = new ArrayList<>();

  @Override
  public Z next() {
    // A(x) = 2 - 1/B(x), where B(x) is the g.f. of A173217 minus x.
    final int n = mB.size();
    mB.add(mSeq.next().subtract(n == 1 ? 1 : 0));
    if (n == 0) {
      mInverse.add(Z.ONE);
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.add(mB.get(j).multiply(mInverse.get(n - j)));
    }
    mInverse.add(sum.negate());
    return sum;
  }
}
