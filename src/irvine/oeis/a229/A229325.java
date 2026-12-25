package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A229325 Total sum of cubes of parts in all partitions of n.
 * @author Gregory Morse
 */
public class A229325 extends Sequence0 {

  private final List<Z> mWeights = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mWeights.size();
    mWeights.add(n == 0 ? Z.ZERO : Functions.SIGMA.z(3, n));
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      total = total.add(mWeights.get(j).multiply(Functions.PARTITIONS.z(n - j)));
    }
    return total;
  }
}
