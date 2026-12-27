package irvine.oeis.a014;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a020.A020556;

/**
 * A014500 Number of graphs with unlabeled (non-isolated) nodes and n labeled edges.
 * @author Sean A. Irvine
 */
public class A014500 extends Sequence0 {

  private final A020556 mSource = new A020556();
  private final ArrayList<Z> mA = new ArrayList<>();
  private final ArrayList<Z> mB = new ArrayList<>();

  @Override
  public Z next() {
    // Compose the e.g.f. of A020556 with log(1+x)/2, then multiply by exp(x/2).
    final int n = mA.size();
    mA.add(mSource.next());
    Z b = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      b = b.add(Functions.STIRLING1.z(n, k).multiply(mA.get(k)).shiftLeft(n - k));
    }
    mB.add(b);
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      sum = sum.add(Binomial.binomial(n, j).multiply(mB.get(j)));
    }
    return sum.shiftRight(n);
  }
}
