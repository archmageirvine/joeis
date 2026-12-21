package irvine.oeis.a144;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A144228 Triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows: T(n,k) = number of simple graphs on n labeled nodes with k edges where each maximally connected subgraph has at most one cycle.
 * @author Gregory Morse
 */
public class A144228 extends A144163 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  protected Z cycles(final int n) {
    // Attach a rooted forest to a cycle of length k.
    while (mCounts.size() <= n) {
      final int j = mCounts.size();
      Z sum = Z.ZERO;
      for (int k = 3; k <= j; ++k) {
        sum = sum.add(Binomial.binomial(j - 1, k - 1).multiply(super.cycles(k)).multiply(Z.valueOf(j).pow(j - k)));
      }
      mCounts.add(sum);
    }
    return mCounts.get(n);
  }
}
