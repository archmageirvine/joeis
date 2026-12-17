package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403373 allocated for Naoki Azuma.
 * @author Sean A. Irvine
 */
public class A403373 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();
  {
    mA.add(null); // 0 unused
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Z max = Z.ZERO;

    for (int u = 1; u <= n / u; ++u) {
      if (n % u == 0) {
        final int v = n / u;
        if (u < v && ((v - u) & 1) == 0) {
          final int k = (v - u) / 2;
          if (mA.get(k).compareTo(max) > 0) {
            max = mA.get(k);
          }
        }
      }
    }

    final Z result = max.add(Z.ONE);
    mA.add(result);
    return result;
  }
}
