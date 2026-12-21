package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A332928 Number of entries in the n-th cycles of all permutations of [2n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332928 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int n = 2 * ++mN;
    // The n/2-th longest cycle has length at most two, with equality
    // precisely for a perfect matching.
    Z sum = Functions.FACTORIAL.z(n).add(Functions.MULTIFACTORIAL.z(2, n - 1));
    for (int k = 1; k < mN; ++k) {
      sum = sum.subtract(Functions.STIRLING1.z(n, k).abs());
    }
    return sum;
  }
}
