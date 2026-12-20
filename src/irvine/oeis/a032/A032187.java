package irvine.oeis.a032;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032187 Shifts left 3 places under "CIJ" (necklace, indistinct, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032187 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO));

  @Override
  public Z next() {
    // A''' = 1 - log(1-A), hence (1-A) A'''' = A'.
    final int n = mA.size();
    Z t = n <= 3 ? Z.ONE : mA.get(n - 3);
    for (int k = 1; k <= n - 4; ++k) {
      t = t.add(Binomial.binomial(n - 4, k).multiply(mA.get(k)).multiply(mA.get(n - k)));
    }
    mA.add(t);
    return t;
  }
}
