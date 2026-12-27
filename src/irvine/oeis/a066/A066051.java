package irvine.oeis.a066;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003040;

/**
 * A066051 Maximal degree of an irreducible representation of the group of n X n signed permutation matrices.
 * @author Gregory Morse
 */
public class A066051 extends Sequence1 {

  private final A003040 mSymmetric = new A003040();
  private final List<Z> mDegrees = new ArrayList<>(Collections.singletonList(Z.ONE));

  @Override
  public Z next() {
    // For bipartitions of sizes k and n-k the two tableau counts can be maximized independently.
    final int n = mDegrees.size();
    mDegrees.add(mSymmetric.next());
    Z max = Z.ZERO;
    for (int k = 0; k <= n / 2; ++k) {
      max = max.max(Binomial.binomial(n, k).multiply(mDegrees.get(k)).multiply(mDegrees.get(n - k)));
    }
    return max;
  }
}
