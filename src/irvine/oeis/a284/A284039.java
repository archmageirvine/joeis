package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007799;

/**
 * A284039 Wiener index of the n-permutation star graph.
 * @author Gregory Morse
 */
public class A284039 extends Sequence1 {

  private final A007799 mDistances = new A007799();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (long j = 1; j <= 3L * (mN - 1) / 2; ++j) {
      total = total.add(mDistances.get((long) mN, j).multiply(j));
    }
    return total.multiply(Functions.FACTORIAL.z(mN)).divide2();
  }
}
