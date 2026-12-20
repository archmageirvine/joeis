package irvine.oeis.a022;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A022541 Related to number of irreducible stick-cutting problems.
 * @author Sean A. Irvine
 */
public class A022541 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int m = Functions.TRIANGULAR.i(++mN);
    final Z[] counts = new Z[m + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int k = mN + 1; k <= 2 * mN - 2; ++k) {
      for (int j = k; j <= m; ++j) {
        counts[j] = counts[j].add(counts[j - k]);
      }
    }
    return counts[m];
  }
}
