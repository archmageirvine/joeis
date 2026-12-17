package irvine.oeis.a007;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007549 Number of increasing rooted connected graphs where every block is a complete graph.
 * @author Sean A. Irvine
 */
public class A007549 extends Sequence1 {

  // For the e.g.f. F put H = exp(F) and G = F' = exp(H - 1).
  // Then H' = H G and G' = H' G, both binomial convolutions.
  private final ArrayList<Z> mH = new ArrayList<>();
  private final ArrayList<Z> mG = new ArrayList<>();

  private Z convolve(final int shift) {
    final int n = mG.size() - 1;
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(mG.get(k)).multiply(mH.get(n - k + shift)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mG.isEmpty()) {
      mH.add(Z.ONE);
      mG.add(Z.ONE);
    } else {
      mH.add(convolve(0));
      mG.add(convolve(1));
    }
    return mG.get(mG.size() - 1);
  }
}
